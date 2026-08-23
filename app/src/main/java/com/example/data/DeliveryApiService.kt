package com.example.data

import com.example.model.CartItem
import com.example.model.DeliveryAddress
import com.example.model.Order
import com.example.model.OrderStatus
import com.example.model.PaymentMethod
import com.example.model.Restaurant
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import java.util.UUID

class DeliveryApiService {

    private val orders = MutableStateFlow<Map<String, Order>>(emptyMap())

    suspend fun getRestaurants(searchQuery: String? = null, cuisineFilter: String? = null): List<Restaurant> {
        delay(380) // Simuliere Netzwerk-Latenz 300-500ms
        return MockDeliveryData.sampleRestaurants.filter { restaurant ->
            val matchesQuery = if (searchQuery.isNullOrBlank()) {
                true
            } else {
                val q = searchQuery.trim().lowercase()
                restaurant.name.lowercase().contains(q) ||
                restaurant.cuisine.lowercase().contains(q) ||
                restaurant.menuItems.any { it.name.lowercase().contains(q) || it.description.lowercase().contains(q) }
            }

            val matchesCuisine = if (cuisineFilter.isNullOrBlank() || cuisineFilter == "Alle") {
                true
            } else {
                restaurant.cuisine.contains(cuisineFilter, ignoreCase = true)
            }

            matchesQuery && matchesCuisine
        }
    }

    suspend fun getRestaurantById(id: String): Restaurant? {
        delay(320) // Simuliere Netzwerk-Latenz
        return MockDeliveryData.sampleRestaurants.find { it.id == id }
    }

    suspend fun placeOrder(
        restaurant: Restaurant,
        items: List<CartItem>,
        address: DeliveryAddress,
        paymentMethod: PaymentMethod,
        tip: Double
    ): Order {
        delay(450) // Simuliere Checkout-Latenz
        val orderId = "ORD-" + UUID.randomUUID().toString().take(6).uppercase()
        val subtotal = items.sumOf { it.totalPrice }
        val total = subtotal + restaurant.deliveryFee + tip

        val order = Order(
            id = orderId,
            restaurantId = restaurant.id,
            restaurantName = restaurant.name,
            restaurantImageRes = restaurant.imageRes,
            items = items,
            subtotal = subtotal,
            deliveryFee = restaurant.deliveryFee,
            tip = tip,
            total = total,
            address = address,
            paymentMethod = paymentMethod,
            status = OrderStatus.PENDING,
            estimatedDeliveryMinutes = restaurant.deliveryTimeMin
        )

        val updatedMap = orders.value.toMutableMap()
        updatedMap[orderId] = order
        orders.value = updatedMap

        return order
    }

    fun getOrderFlow(orderId: String): Flow<Order?> = flow {
        while (true) {
            val currentOrder = orders.value[orderId]
            emit(currentOrder)
            delay(1000) // Poll-Check
        }
    }

    fun advanceOrderStatus(orderId: String) {
        val currentOrder = orders.value[orderId] ?: return
        val nextStatus = when (currentOrder.status) {
            OrderStatus.PENDING -> OrderStatus.ACCEPTED
            OrderStatus.ACCEPTED -> OrderStatus.PREPARING
            OrderStatus.PREPARING -> OrderStatus.DELIVERING
            OrderStatus.DELIVERING -> OrderStatus.DELIVERED
            OrderStatus.DELIVERED -> OrderStatus.DELIVERED
        }

        if (nextStatus != currentOrder.status) {
            val updatedOrder = currentOrder.copy(status = nextStatus)
            val updatedMap = orders.value.toMutableMap()
            updatedMap[orderId] = updatedOrder
            orders.value = updatedMap
        }
    }
}
