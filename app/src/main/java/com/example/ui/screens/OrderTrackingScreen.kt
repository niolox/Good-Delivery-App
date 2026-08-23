package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.OutdoorGrill
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Order
import com.example.model.OrderStatus
import com.example.ui.components.EmptyStateView
import com.example.ui.components.PriceRow
import com.example.ui.components.StatusBadge
import com.example.ui.components.formatPrice
import com.example.ui.theme.DeliveryOrangeLight
import com.example.ui.theme.DeliveryOrangePrimary
import com.example.ui.theme.StatusGreen
import com.example.viewmodel.DeliveryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderTrackingScreen(
    orderId: String,
    viewModel: DeliveryViewModel,
    onNavigateHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeOrder by viewModel.activeOrder.collectAsState()
    val remainingSeconds by viewModel.trackingRemainingSeconds.collectAsState()

    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val formattedTime = String.format("%02d:%02d", minutes, seconds)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Live-Bestellverfolgung",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "Bestell-ID: #$orderId",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onNavigateHome,
                        modifier = Modifier.testTag("track_home_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Zur Startseite",
                            tint = DeliveryOrangePrimary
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
        if (activeOrder == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                EmptyStateView(
                    title = "Keine aktive Bestellung gefunden",
                    message = "Starte eine neue Bestellung in der Restaurant-Übersicht.",
                    actionLabel = "Zu den Restaurants",
                    onAction = onNavigateHome
                )
            }
            return@Scaffold
        }

        val order = activeOrder!!
        val currentStep = order.status.stepIndex
        val progress = (currentStep + 1) / 5f

        val animatedProgress by animateFloatAsState(
            targetValue = progress,
            animationSpec = tween(600, easing = FastOutSlowInEasing),
            label = "order_progress"
        )

        LazyColumn(
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding(),
                bottom = innerPadding.calculateBottomPadding() + 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Live Status Header Card
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (order.status == OrderStatus.DELIVERED) {
                            StatusGreen.copy(alpha = 0.15f)
                        } else {
                            DeliveryOrangePrimary.copy(alpha = 0.12f)
                        }
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        StatusBadge(status = order.status)

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = order.status.titleDe,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (order.status == OrderStatus.DELIVERED) StatusGreen else DeliveryOrangePrimary
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = order.status.descriptionDe,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Countdown
                        if (order.status != OrderStatus.DELIVERED) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surface,
                                shadowElevation = 1.dp
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Timer,
                                        contentDescription = null,
                                        tint = DeliveryOrangePrimary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Voraussichtliche Lieferung in $formattedTime Min",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            LinearProgressIndicator(
                                progress = { animatedProgress },
                                color = DeliveryOrangePrimary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                        } else {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = StatusGreen,
                                contentColor = Color.White
                            ) {
                                Text(
                                    text = "✓ Guten Appetit wünscht ${order.restaurantName}!",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Stepper Card
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Lieferfortschritt",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        OrderStatusStepItem(
                            stepNumber = 1,
                            title = "Bestellung aufgegeben",
                            subtitle = "Deine Bestellung wurde übermittelt",
                            isCompleted = currentStep >= 0,
                            isActive = currentStep == 0,
                            icon = Icons.Default.Receipt,
                            isLast = false
                        )

                        OrderStatusStepItem(
                            stepNumber = 2,
                            title = "Restaurant hat bestätigt",
                            subtitle = "${order.restaurantName} bereitet alles vor",
                            isCompleted = currentStep >= 1,
                            isActive = currentStep == 1,
                            icon = Icons.Default.CheckCircle,
                            isLast = false
                        )

                        OrderStatusStepItem(
                            stepNumber = 3,
                            title = "Zubereitung in der Küche",
                            subtitle = "Deine Speisen werden frisch gekocht",
                            isCompleted = currentStep >= 2,
                            isActive = currentStep == 2,
                            icon = Icons.Default.OutdoorGrill,
                            isLast = false
                        )

                        OrderStatusStepItem(
                            stepNumber = 4,
                            title = "Kurier ist unterwegs",
                            subtitle = "Lieferung erfolgt kontaktlos an deine Haustür",
                            isCompleted = currentStep >= 3,
                            isActive = currentStep == 3,
                            icon = Icons.Default.DeliveryDining,
                            isLast = false
                        )

                        OrderStatusStepItem(
                            stepNumber = 5,
                            title = "Geliefert",
                            subtitle = "Bestellung erfolgreich übergeben",
                            isCompleted = currentStep >= 4,
                            isActive = currentStep == 4,
                            icon = Icons.Default.Home,
                            isLast = true
                        )
                    }
                }
            }

            // Courier / Support Quick Contact
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { /* Call driver simulation */ },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Kurier anrufen", fontSize = 12.sp)
                    }

                    OutlinedButton(
                        onClick = { /* Support */ },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.SupportAgent, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Support-Chat", fontSize = 12.sp)
                    }
                }
            }

            // Order Details Accordion / Summary Card
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Bestelldetails",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Restaurant: ${order.restaurantName}",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = DeliveryOrangePrimary
                        )

                        Text(
                            text = "Lieferadresse: ${order.address.fullAddress}",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Text(
                            text = "Zahlung: ${order.paymentMethod.title}",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider()
                        Spacer(modifier = Modifier.height(12.dp))

                        order.items.forEach { item ->
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp)
                            ) {
                                Text(
                                    text = "${item.quantity}x ${item.menuItem.name}",
                                    fontSize = 13.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = formatPrice(item.totalPrice),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        HorizontalDivider()
                        Spacer(modifier = Modifier.height(10.dp))

                        PriceRow(label = "Zwischensumme", value = formatPrice(order.subtotal))
                        PriceRow(
                            label = "Liefergebühr",
                            value = if (order.deliveryFee == 0.0) "Kostenlos" else formatPrice(order.deliveryFee)
                        )
                        if (order.tip > 0) {
                            PriceRow(label = "Trinkgeld", value = formatPrice(order.tip))
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Gesamtbetrag",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp
                            )
                            Text(
                                text = formatPrice(order.total),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                                color = DeliveryOrangePrimary
                            )
                        }
                    }
                }
            }

            // Return to Restaurants Button
            item {
                Button(
                    onClick = onNavigateHome,
                    colors = ButtonDefaults.buttonColors(containerColor = DeliveryOrangePrimary),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .padding(horizontal = 16.dp)
                        .testTag("back_to_home_button")
                ) {
                    Text(
                        text = "Zurück zur Restaurant-Übersicht",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun OrderStatusStepItem(
    stepNumber: Int,
    title: String,
    subtitle: String,
    isCompleted: Boolean,
    isActive: Boolean,
    icon: ImageVector,
    isLast: Boolean
) {
    val iconColor = if (isCompleted) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
    val circleBg = when {
        isActive -> DeliveryOrangePrimary
        isCompleted -> StatusGreen
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    Row(modifier = Modifier.fillMaxWidth()) {
        // Circle & Line Column
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(36.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(circleBg)
            ) {
                if (isCompleted && !isActive) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                } else {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(36.dp)
                        .background(
                            if (isCompleted) StatusGreen else MaterialTheme.colorScheme.surfaceVariant
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(14.dp))

        // Text Info
        Column(modifier = Modifier.padding(bottom = if (isLast) 0.dp else 20.dp)) {
            Text(
                text = title,
                fontWeight = if (isActive || isCompleted) FontWeight.Bold else FontWeight.Medium,
                fontSize = 14.sp,
                color = if (isActive) DeliveryOrangePrimary else MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
