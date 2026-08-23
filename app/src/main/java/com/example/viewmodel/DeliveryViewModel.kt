package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.DeliveryApiService
import com.example.model.CartItem
import com.example.model.DeliveryAddress
import com.example.model.MenuItem
import com.example.model.Order
import com.example.model.OrderStatus
import com.example.model.PaymentMethod
import com.example.model.Restaurant
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface RestaurantListUiState {
    data object Loading : RestaurantListUiState
    data class Success(val restaurants: List<Restaurant>) : RestaurantListUiState
    data object Empty : RestaurantListUiState
}

data class CartState(
    val restaurant: Restaurant? = null,
    val items: List<CartItem> = emptyList(),
    val tip: Double = 0.0,
    val isDrawerOpen: Boolean = false
) {
    val itemCount: Int get() = items.sumOf { it.quantity }
    val subtotal: Double get() = items.sumOf { it.totalPrice }
    val deliveryFee: Double get() = restaurant?.deliveryFee ?: 0.0
    val total: Double get() = subtotal + deliveryFee + tip
    val isBelowMinOrder: Boolean get() = (restaurant?.minOrderValue ?: 0.0) > subtotal
    val amountToMinOrder: Double get() = ((restaurant?.minOrderValue ?: 0.0) - subtotal).coerceAtLeast(0.0)
}

class DeliveryViewModel(
    private val apiService: DeliveryApiService = DeliveryApiService()
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedCuisine = MutableStateFlow("Alle")
    val selectedCuisine = _selectedCuisine.asStateFlow()

    private val _rawRestaurants = MutableStateFlow<List<Restaurant>>(emptyList())
    private val _isLoadingRestaurants = MutableStateFlow(true)

    val restaurantListState: StateFlow<RestaurantListUiState> = combine(
        _isLoadingRestaurants,
        _rawRestaurants
    ) { loading, list ->
        when {
            loading -> RestaurantListUiState.Loading
            list.isEmpty() -> RestaurantListUiState.Empty
            else -> RestaurantListUiState.Success(list)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), RestaurantListUiState.Loading)

    private val _selectedRestaurant = MutableStateFlow<Restaurant?>(null)
    val selectedRestaurant = _selectedRestaurant.asStateFlow()

    private val _isLoadingDetail = MutableStateFlow(false)
    val isLoadingDetail = _isLoadingDetail.asStateFlow()

    // Cart
    private val _cartState = MutableStateFlow(CartState())
    val cartState = _cartState.asStateFlow()

    // Restaurant switch confirmation dialog
    private val _pendingSwitch = MutableStateFlow<Pair<Restaurant, MenuItem>?>(null)
    val pendingSwitch = _pendingSwitch.asStateFlow()

    // Checkout
    private val _deliveryAddress = MutableStateFlow(DeliveryAddress())
    val deliveryAddress = _deliveryAddress.asStateFlow()

    private val _paymentMethod = MutableStateFlow(PaymentMethod.CARD)
    val paymentMethod = _paymentMethod.asStateFlow()

    private val _deliveryTimeSlot = MutableStateFlow("Schnellstmöglich (ca. 25–35 Min)")
    val deliveryTimeSlot = _deliveryTimeSlot.asStateFlow()

    private val _isPlacingOrder = MutableStateFlow(false)
    val isPlacingOrder = _isPlacingOrder.asStateFlow()

    // Active Order for Tracking
    private val _activeOrder = MutableStateFlow<Order?>(null)
    val activeOrder = _activeOrder.asStateFlow()

    private val _trackingRemainingSeconds = MutableStateFlow(25 * 60)
    val trackingRemainingSeconds = _trackingRemainingSeconds.asStateFlow()

    private var trackingJob: Job? = null

    // Favorites
    private val _favoriteRestaurantIds = MutableStateFlow<Set<String>>(setOf("rest_1", "rest_3"))
    val favoriteRestaurantIds = _favoriteRestaurantIds.asStateFlow()

    val favoriteRestaurants: StateFlow<List<Restaurant>> = combine(
        _rawRestaurants,
        _favoriteRestaurantIds
    ) { allList, favIds ->
        allList.filter { favIds.contains(it.id) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadRestaurants()
    }

    fun loadRestaurants() {
        viewModelScope.launch {
            _isLoadingRestaurants.value = true
            val results = apiService.getRestaurants(
                searchQuery = _searchQuery.value,
                cuisineFilter = _selectedCuisine.value
            )
            _rawRestaurants.value = results
            _isLoadingRestaurants.value = false
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        loadRestaurants()
    }

    fun onCuisineSelected(cuisine: String) {
        _selectedCuisine.value = cuisine
        loadRestaurants()
    }

    fun selectRestaurant(restaurantId: String) {
        viewModelScope.launch {
            _isLoadingDetail.value = true
            val rest = apiService.getRestaurantById(restaurantId)
            _selectedRestaurant.value = rest
            _isLoadingDetail.value = false
        }
    }

    // Cart Operations
    fun addToCart(restaurant: Restaurant, menuItem: MenuItem) {
        val currentCart = _cartState.value
        if (currentCart.restaurant != null && currentCart.restaurant.id != restaurant.id && currentCart.items.isNotEmpty()) {
            // Cart belongs to another restaurant -> trigger dialog
            _pendingSwitch.value = Pair(restaurant, menuItem)
            return
        }

        val existingIndex = currentCart.items.indexOfFirst { it.menuItem.id == menuItem.id }
        val updatedItems = currentCart.items.toMutableList()

        if (existingIndex >= 0) {
            val existing = updatedItems[existingIndex]
            updatedItems[existingIndex] = existing.copy(quantity = existing.quantity + 1)
        } else {
            updatedItems.add(CartItem(menuItem = menuItem, quantity = 1))
        }

        _cartState.value = currentCart.copy(
            restaurant = restaurant,
            items = updatedItems
        )
    }

    fun confirmRestaurantSwitch() {
        val pending = _pendingSwitch.value ?: return
        _pendingSwitch.value = null
        // Clear old cart and add the new item
        _cartState.value = CartState(
            restaurant = pending.first,
            items = listOf(CartItem(menuItem = pending.second, quantity = 1))
        )
    }

    fun dismissRestaurantSwitch() {
        _pendingSwitch.value = null
    }

    fun incrementQuantity(menuItemId: String) {
        val currentCart = _cartState.value
        val updatedItems = currentCart.items.map { item ->
            if (item.menuItem.id == menuItemId) {
                item.copy(quantity = item.quantity + 1)
            } else item
        }
        _cartState.value = currentCart.copy(items = updatedItems)
    }

    fun decrementQuantity(menuItemId: String) {
        val currentCart = _cartState.value
        val target = currentCart.items.find { it.menuItem.id == menuItemId } ?: return
        val updatedItems = if (target.quantity > 1) {
            currentCart.items.map {
                if (it.menuItem.id == menuItemId) it.copy(quantity = it.quantity - 1) else it
            }
        } else {
            currentCart.items.filter { it.menuItem.id != menuItemId }
        }

        val newRestaurant = if (updatedItems.isEmpty()) null else currentCart.restaurant
        _cartState.value = currentCart.copy(
            restaurant = newRestaurant,
            items = updatedItems
        )
    }

    fun removeFromCart(menuItemId: String) {
        val currentCart = _cartState.value
        val updatedItems = currentCart.items.filter { it.menuItem.id != menuItemId }
        val newRestaurant = if (updatedItems.isEmpty()) null else currentCart.restaurant
        _cartState.value = currentCart.copy(
            restaurant = newRestaurant,
            items = updatedItems
        )
    }

    fun clearCart() {
        _cartState.value = CartState()
    }

    fun setTip(amount: Double) {
        _cartState.value = _cartState.value.copy(tip = amount)
    }

    fun setCartDrawerOpen(isOpen: Boolean) {
        _cartState.value = _cartState.value.copy(isDrawerOpen = isOpen)
    }

    // Checkout & Order
    fun updateDeliveryAddress(address: DeliveryAddress) {
        _deliveryAddress.value = address
    }

    fun setPaymentMethod(method: PaymentMethod) {
        _paymentMethod.value = method
    }

    fun setDeliveryTimeSlot(slot: String) {
        _deliveryTimeSlot.value = slot
    }

    fun placeOrder(onOrderPlaced: (String) -> Unit) {
        val currentCart = _cartState.value
        val rest = currentCart.restaurant ?: return
        if (currentCart.items.isEmpty()) return

        viewModelScope.launch {
            _isPlacingOrder.value = true
            val order = apiService.placeOrder(
                restaurant = rest,
                items = currentCart.items,
                address = _deliveryAddress.value,
                paymentMethod = _paymentMethod.value,
                tip = currentCart.tip
            )
            _activeOrder.value = order
            _isPlacingOrder.value = false
            clearCart()
            startOrderTracking(order.id)
            onOrderPlaced(order.id)
        }
    }

    fun startOrderTracking(orderId: String) {
        trackingJob?.cancel()
        _trackingRemainingSeconds.value = 25 * 60 // 25 Min Startzeit

        trackingJob = viewModelScope.launch {
            var step = 0
            while (true) {
                delay(1000)
                // Decrement timer
                if (_trackingRemainingSeconds.value > 0) {
                    _trackingRemainingSeconds.value = _trackingRemainingSeconds.value - 1
                }

                step++
                // Alle 10s den Bestellstatus einen Schritt weiter schalten
                if (step % 10 == 0) {
                    val curr = _activeOrder.value
                    if (curr != null) {
                        val nextStatus = when (curr.status) {
                            OrderStatus.PENDING -> OrderStatus.ACCEPTED
                            OrderStatus.ACCEPTED -> OrderStatus.PREPARING
                            OrderStatus.PREPARING -> OrderStatus.DELIVERING
                            OrderStatus.DELIVERING -> OrderStatus.DELIVERED
                            OrderStatus.DELIVERED -> OrderStatus.DELIVERED
                        }
                        if (nextStatus != curr.status) {
                            _activeOrder.value = curr.copy(status = nextStatus)
                        }
                    }
                }
            }
        }
    }

    fun getItemQuantityInCart(menuItemId: String): Int {
        return _cartState.value.items.find { it.menuItem.id == menuItemId }?.quantity ?: 0
    }

    fun toggleFavorite(restaurantId: String) {
        val current = _favoriteRestaurantIds.value
        _favoriteRestaurantIds.value = if (current.contains(restaurantId)) {
            current - restaurantId
        } else {
            current + restaurantId
        }
    }

    fun isFavorite(restaurantId: String): Boolean {
        return _favoriteRestaurantIds.value.contains(restaurantId)
    }
}
