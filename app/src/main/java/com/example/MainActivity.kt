package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.components.CartBottomSheet
import com.example.ui.components.FloatingCartBar
import com.example.ui.screens.CheckoutScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.OrderTrackingScreen
import com.example.ui.screens.RestaurantDetailScreen
import com.example.ui.screens.RestaurantListScreen
import com.example.ui.theme.AccentRed
import com.example.ui.theme.DeliveryOrangePrimary
import com.example.ui.theme.LieferserviceTheme
import com.example.viewmodel.DeliveryViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LieferserviceTheme {
                LieferserviceApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LieferserviceApp(
    viewModel: DeliveryViewModel = viewModel()
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val cartState by viewModel.cartState.collectAsState()
    val favoriteIds by viewModel.favoriteRestaurantIds.collectAsState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val coroutineScope = rememberCoroutineScope()

    val isMainTab = currentRoute == "restaurant_list" || currentRoute == "favorites"
    val showFloatingCart = cartState.items.isNotEmpty() &&
            (isMainTab || currentRoute?.startsWith("restaurant_detail") == true)

    Scaffold(
        bottomBar = {
            if (isMainTab) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp,
                    modifier = Modifier.testTag("bottom_nav_bar")
                ) {
                    NavigationBarItem(
                        selected = currentRoute == "restaurant_list",
                        onClick = {
                            if (currentRoute != "restaurant_list") {
                                navController.navigate("restaurant_list") {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (currentRoute == "restaurant_list") Icons.Filled.Restaurant else Icons.Outlined.Restaurant,
                                contentDescription = "Entdecken"
                            )
                        },
                        label = { Text("Entdecken") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = DeliveryOrangePrimary,
                            selectedTextColor = DeliveryOrangePrimary,
                            indicatorColor = DeliveryOrangePrimary.copy(alpha = 0.15f)
                        ),
                        modifier = Modifier.testTag("tab_explore")
                    )

                    NavigationBarItem(
                        selected = currentRoute == "favorites",
                        onClick = {
                            if (currentRoute != "favorites") {
                                navController.navigate("favorites") {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            BadgedBox(
                                badge = {
                                    if (favoriteIds.isNotEmpty()) {
                                        Badge(
                                            containerColor = AccentRed,
                                            contentColor = Color.White
                                        ) {
                                            Text(favoriteIds.size.toString(), fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = if (currentRoute == "favorites") Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = "Favoriten"
                                )
                            }
                        },
                        label = { Text("Favoriten") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = DeliveryOrangePrimary,
                            selectedTextColor = DeliveryOrangePrimary,
                            indicatorColor = DeliveryOrangePrimary.copy(alpha = 0.15f)
                        ),
                        modifier = Modifier.testTag("tab_favorites")
                    )
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { scaffoldPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = if (isMainTab) scaffoldPadding.calculateBottomPadding() else 0.dp)
        ) {
            NavHost(
                navController = navController,
                startDestination = "restaurant_list",
                modifier = Modifier.fillMaxSize()
            ) {
                composable("restaurant_list") {
                    RestaurantListScreen(
                        viewModel = viewModel,
                        onRestaurantClick = { restaurantId ->
                            navController.navigate("restaurant_detail/$restaurantId")
                        }
                    )
                }

                composable("favorites") {
                    FavoritesScreen(
                        viewModel = viewModel,
                        onRestaurantClick = { restaurantId ->
                            navController.navigate("restaurant_detail/$restaurantId")
                        },
                        onExploreClick = {
                            navController.navigate("restaurant_list") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }

                composable(
                    route = "restaurant_detail/{restaurantId}",
                    arguments = listOf(navArgument("restaurantId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val restaurantId = backStackEntry.arguments?.getString("restaurantId") ?: ""
                    RestaurantDetailScreen(
                        restaurantId = restaurantId,
                        viewModel = viewModel,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }

                composable("checkout") {
                    CheckoutScreen(
                        viewModel = viewModel,
                        onNavigateBack = { navController.popBackStack() },
                        onOrderSuccess = { orderId ->
                            navController.navigate("order_tracking/$orderId") {
                                popUpTo("restaurant_list") { inclusive = false }
                            }
                        }
                    )
                }

                composable(
                    route = "order_tracking/{orderId}",
                    arguments = listOf(navArgument("orderId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val orderId = backStackEntry.arguments?.getString("orderId") ?: ""
                    OrderTrackingScreen(
                        orderId = orderId,
                        viewModel = viewModel,
                        onNavigateHome = {
                            navController.navigate("restaurant_list") {
                                popUpTo("restaurant_list") { inclusive = true }
                            }
                        }
                    )
                }
            }

            // Floating Cart Bar (appears on List, Favorites & Detail when items in cart)
            if (showFloatingCart) {
                FloatingCartBar(
                    cartState = cartState,
                    onClick = {
                        viewModel.setCartDrawerOpen(true)
                    },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .then(
                            if (isMainTab) Modifier.padding(bottom = 8.dp)
                            else Modifier.navigationBarsPadding()
                        )
                )
            }

            // Cart Drawer / BottomSheet
            if (cartState.isDrawerOpen) {
                CartBottomSheet(
                    cartState = cartState,
                    sheetState = sheetState,
                    onDismiss = {
                        coroutineScope.launch { sheetState.hide() }.invokeOnCompletion {
                            viewModel.setCartDrawerOpen(false)
                        }
                    },
                    onIncrement = { menuItemId -> viewModel.incrementQuantity(menuItemId) },
                    onDecrement = { menuItemId -> viewModel.decrementQuantity(menuItemId) },
                    onRemove = { menuItemId -> viewModel.removeFromCart(menuItemId) },
                    onClearCart = { viewModel.clearCart() },
                    onTipSelected = { tip -> viewModel.setTip(tip) },
                    onProceedToCheckout = {
                        coroutineScope.launch { sheetState.hide() }.invokeOnCompletion {
                            viewModel.setCartDrawerOpen(false)
                            navController.navigate("checkout")
                        }
                    }
                )
            }
        }
    }
}
