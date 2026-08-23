package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CartItem
import com.example.ui.theme.DeliveryOrangeContainer
import com.example.ui.theme.DeliveryOrangePrimary
import com.example.ui.theme.StatusGreen
import com.example.viewmodel.CartState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartBottomSheet(
    cartState: CartState,
    sheetState: SheetState,
    onDismiss: () -> Unit,
    onIncrement: (String) -> Unit,
    onDecrement: (String) -> Unit,
    onRemove: (String) -> Unit,
    onClearCart: () -> Unit,
    onTipSelected: (Double) -> Unit,
    onProceedToCheckout: () -> Unit,
    modifier: Modifier = Modifier
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .navigationBarsPadding()
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = "Warenkorb",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (cartState.restaurant != null) {
                        Text(
                            text = cartState.restaurant.name,
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeliveryOrangePrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                if (cartState.items.isNotEmpty()) {
                    TextButton(
                        onClick = onClearCart,
                        modifier = Modifier.testTag("clear_cart_button")
                    ) {
                        Text(
                            text = "Leeren",
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (cartState.items.isEmpty()) {
                EmptyStateView(
                    title = "Dein Warenkorb ist leer",
                    message = "Füge köstliche Gerichte aus der Speisekarte hinzu.",
                    icon = Icons.Default.ShoppingBag,
                    modifier = Modifier.padding(vertical = 24.dp)
                )
            } else {
                // Min Order banner
                if (cartState.isBelowMinOrder) {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Noch ${formatPrice(cartState.amountToMinOrder)} bis zum Mindestbestellwert (${formatPrice(cartState.restaurant?.minOrderValue ?: 0.0)})",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // Item list
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cartState.items, key = { it.menuItem.id }) { item ->
                        CartItemRow(
                            item = item,
                            onIncrement = { onIncrement(item.menuItem.id) },
                            onDecrement = { onDecrement(item.menuItem.id) },
                            onRemove = { onRemove(item.menuItem.id) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Courier Tip Chips
                Text(
                    text = "Trinkgeld für den Kurier",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    listOf(0.0, 1.0, 2.0, 3.0).forEach { tipAmount ->
                        val isSelected = cartState.tip == tipAmount
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = if (isSelected) DeliveryOrangePrimary else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onTipSelected(tipAmount) }
                        ) {
                            Text(
                                text = if (tipAmount == 0.0) "Kein" else "+ ${formatPrice(tipAmount)}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))

                // Price Breakdown
                PriceRow(label = "Zwischensumme", value = formatPrice(cartState.subtotal))
                PriceRow(
                    label = "Liefergebühr",
                    value = if (cartState.deliveryFee == 0.0) "Kostenlos" else formatPrice(cartState.deliveryFee),
                    isGreen = cartState.deliveryFee == 0.0
                )
                if (cartState.tip > 0) {
                    PriceRow(label = "Trinkgeld", value = formatPrice(cartState.tip))
                }

                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Gesamtsumme",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = formatPrice(cartState.total),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = DeliveryOrangePrimary
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Checkout CTA Button
                Button(
                    onClick = onProceedToCheckout,
                    enabled = !cartState.isBelowMinOrder,
                    colors = ButtonDefaults.buttonColors(containerColor = DeliveryOrangePrimary),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("proceed_checkout_button")
                ) {
                    Text(
                        text = if (cartState.isBelowMinOrder) {
                            "Mindestbestellwert nicht erreicht"
                        } else {
                            "Zur Kasse • ${formatPrice(cartState.total)}"
                        },
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun CartItemRow(
    item: CartItem,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onRemove: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.padding(12.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.menuItem.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = formatPrice(item.totalPrice),
                    fontWeight = FontWeight.SemiBold,
                    color = DeliveryOrangePrimary,
                    fontSize = 13.sp
                )
            }

            QuantityStepper(
                quantity = item.quantity,
                onIncrement = onIncrement,
                onDecrement = onDecrement
            )
        }
    }
}

@Composable
fun PriceRow(label: String, value: String, isGreen: Boolean = false) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp)
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (isGreen) StatusGreen else MaterialTheme.colorScheme.onSurface
        )
    }
}
