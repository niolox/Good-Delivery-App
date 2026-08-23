package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MenuItem
import com.example.model.Restaurant
import com.example.ui.components.EmptyStateView
import com.example.ui.components.LoadingSpinner
import com.example.ui.components.QuantityStepper
import com.example.ui.components.RatingBadge
import com.example.ui.components.RestaurantSwitchDialog
import com.example.ui.components.formatPrice
import com.example.ui.theme.AccentRed
import com.example.ui.theme.AccentRedContainer
import com.example.ui.theme.DeliveryOrangePrimary
import com.example.ui.theme.RatingGold
import com.example.ui.theme.StatusGreen
import com.example.viewmodel.DeliveryViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestaurantDetailScreen(
    restaurantId: String,
    viewModel: DeliveryViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedRestaurant by viewModel.selectedRestaurant.collectAsState()
    val isLoading by viewModel.isLoadingDetail.collectAsState()
    val cartState by viewModel.cartState.collectAsState()
    val pendingSwitch by viewModel.pendingSwitch.collectAsState()
    val favoriteIds by viewModel.favoriteRestaurantIds.collectAsState()

    LaunchedEffect(restaurantId) {
        viewModel.selectRestaurant(restaurantId)
    }

    // Confirmation dialog for switching restaurants
    RestaurantSwitchDialog(
        pendingSwitch = pendingSwitch,
        currentRestaurantName = cartState.restaurant?.name,
        onConfirm = { viewModel.confirmRestaurantSwitch() },
        onDismiss = { viewModel.dismissRestaurantSwitch() }
    )

    if (isLoading || selectedRestaurant == null) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Restaurant laden...") },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück")
                        }
                    }
                )
            }
        ) { padding ->
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                LoadingSpinner(text = "Lade Speisekarte...")
            }
        }
        return
    }

    val restaurant = selectedRestaurant!!
    var selectedCategoryIndex by remember { mutableIntStateOf(0) }
    val categories = remember(restaurant) {
        val list = mutableListOf("Alle")
        list.addAll(restaurant.categories)
        list.distinct()
    }

    val filteredMenuItems = remember(selectedCategoryIndex, restaurant) {
        val selectedCategory = categories[selectedCategoryIndex]
        if (selectedCategory == "Alle") {
            restaurant.menuItems
        } else if (selectedCategory == "Beliebt") {
            restaurant.menuItems.filter { it.isPopular }
        } else {
            restaurant.menuItems.filter { it.category.equals(selectedCategory, ignoreCase = true) }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = restaurant.name,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("nav_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Zurück"
                        )
                    }
                },
                actions = {
                    val isFav = favoriteIds.contains(restaurant.id)
                    IconButton(
                        onClick = { viewModel.toggleFavorite(restaurant.id) },
                        modifier = Modifier.testTag("detail_favorite_button")
                    ) {
                        Icon(
                            imageVector = if (isFav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = if (isFav) "Aus Favoriten entfernen" else "Zu Favoriten hinzufügen",
                            tint = if (isFav) AccentRed else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        modifier = modifier
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding(),
                bottom = innerPadding.calculateBottomPadding() + 84.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                ) {
                    Image(
                        painter = painterResource(id = restaurant.imageRes),
                        contentDescription = restaurant.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f)),
                                    startY = 60f
                                )
                            )
                    )

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = restaurant.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            text = "${restaurant.cuisine} • ${restaurant.address}",
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }

            // Info row (Rating, delivery time, fee, min order)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InfoPill(
                        icon = Icons.Default.Star,
                        iconTint = RatingGold,
                        text = "${restaurant.rating} (${restaurant.reviewCount})",
                        modifier = Modifier.weight(1f)
                    )
                    InfoPill(
                        icon = Icons.Default.Timer,
                        iconTint = DeliveryOrangePrimary,
                        text = "${restaurant.deliveryTimeMin}–${restaurant.deliveryTimeMin + 10} Min",
                        modifier = Modifier.weight(1f)
                    )
                    InfoPill(
                        icon = Icons.Default.Info,
                        iconTint = StatusGreen,
                        text = if (restaurant.deliveryFee == 0.0) "0€ Lieferg." else formatPrice(restaurant.deliveryFee),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Category Tab Bar
            item {
                ScrollableTabRow(
                    selectedTabIndex = selectedCategoryIndex,
                    edgePadding = 16.dp,
                    indicator = { tabPositions ->
                        if (selectedCategoryIndex < tabPositions.size) {
                            TabRowDefaults.SecondaryIndicator(
                                modifier = Modifier.tabIndicatorOffset(tabPositions[selectedCategoryIndex]),
                                color = DeliveryOrangePrimary,
                                height = 3.dp
                            )
                        }
                    },
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    categories.forEachIndexed { index, category ->
                        Tab(
                            selected = selectedCategoryIndex == index,
                            onClick = { selectedCategoryIndex = index },
                            text = {
                                Text(
                                    text = category,
                                    fontWeight = if (selectedCategoryIndex == index) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedCategoryIndex == index) DeliveryOrangePrimary else MaterialTheme.colorScheme.onSurface,
                                    fontSize = 14.sp
                                )
                            },
                            modifier = Modifier.testTag("category_tab_$category")
                        )
                    }
                }
            }

            // Menu Items List
            if (filteredMenuItems.isEmpty()) {
                item {
                    EmptyStateView(
                        title = "Keine Gerichte in dieser Kategorie",
                        message = "Wähle eine andere Kategorie aus."
                    )
                }
            } else {
                items(filteredMenuItems, key = { it.id }) { menuItem ->
                    val quantityInCart = viewModel.getItemQuantityInCart(menuItem.id)

                    MenuItemCard(
                        menuItem = menuItem,
                        quantityInCart = quantityInCart,
                        onAdd = { viewModel.addToCart(restaurant, menuItem) },
                        onIncrement = { viewModel.incrementQuantity(menuItem.id) },
                        onDecrement = { viewModel.decrementQuantity(menuItem.id) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = text,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun MenuItemCard(
    menuItem: MenuItem,
    quantityInCart: Int,
    onAdd: () -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("menu_item_card_${menuItem.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Text info
            Column(modifier = Modifier.weight(1f)) {
                // Dietary Tags
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (menuItem.isPopular) {
                        BadgePill(text = "★ Beliebt", color = RatingGold.copy(alpha = 0.2f), textColor = Color(0xFFFFB300))
                    }
                    if (menuItem.isVegetarian) {
                        BadgePill(text = "🌱 Veggie", color = StatusGreen.copy(alpha = 0.2f), textColor = StatusGreen)
                    }
                    if (menuItem.isSpicy) {
                        BadgePill(text = "🔥 Scharf", color = AccentRedContainer, textColor = AccentRed)
                    }
                }

                if (menuItem.isPopular || menuItem.isVegetarian || menuItem.isSpicy) {
                    Spacer(modifier = Modifier.height(4.dp))
                }

                Text(
                    text = menuItem.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = menuItem.description,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = formatPrice(menuItem.price),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp,
                    color = DeliveryOrangePrimary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Action / Stepper or Add button
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.align(Alignment.CenterVertically)
            ) {
                if (quantityInCart > 0) {
                    QuantityStepper(
                        quantity = quantityInCart,
                        onIncrement = onIncrement,
                        onDecrement = onDecrement
                    )
                } else {
                    Button(
                        onClick = onAdd,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeliveryOrangePrimary),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        modifier = Modifier.testTag("add_item_button_${menuItem.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Hinzufügen",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Hinzufügen",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BadgePill(text: String, color: Color, textColor: Color) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = color
    ) {
        Text(
            text = text,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}
