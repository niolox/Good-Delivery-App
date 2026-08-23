package com.example.model

data class Restaurant(
    val id: String,
    val name: String,
    val imageRes: Int,
    val cuisine: String,
    val rating: Double,
    val reviewCount: Int,
    val deliveryTimeMin: Int,
    val deliveryFee: Double,
    val minOrderValue: Double,
    val categories: List<String>,
    val menuItems: List<MenuItem> = emptyList(),
    val address: String = "Musterstraße 12, 10115 Berlin",
    val promoBadge: String? = null
)

data class MenuItem(
    val id: String,
    val restaurantId: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageRes: Int? = null,
    val category: String,
    val isPopular: Boolean = false,
    val isVegetarian: Boolean = false,
    val isSpicy: Boolean = false
)

data class CartItem(
    val menuItem: MenuItem,
    val quantity: Int = 1,
    val specialInstructions: String = ""
) {
    val totalPrice: Double get() = menuItem.price * quantity
}

enum class OrderStatus(
    val titleDe: String,
    val descriptionDe: String,
    val stepIndex: Int
) {
    PENDING("Bestellung eingegangen", "Wir übermitteln deine Bestellung an das Restaurant.", 0),
    ACCEPTED("Vom Restaurant bestätigt", "Das Restaurant hat deine Bestellung angenommen.", 1),
    PREPARING("Wird frisch zubereitet", "Dein Essen brutzelt gerade in der Küche.", 2),
    DELIVERING("Kurier ist unterwegs", "Der Lieferant ist mit deinem Essen auf dem Weg.", 3),
    DELIVERED("Erfolgreich geliefert", "Guten Appetit! Lass es dir schmecken.", 4)
}

enum class PaymentMethod(
    val title: String,
    val subtitle: String
) {
    CARD("Kreditkarte", "Mastercard, Visa, Apple Pay"),
    PAYPAL("PayPal", "Schnell & sicher online bezahlen"),
    KLARNA("Klarna Sofort", "Direkte Banküberweisung"),
    CASH("Barzahlung", "Passend an der Haustür zahlen")
}

data class DeliveryAddress(
    val recipientName: String = "Max Mustermann",
    val street: String = "Friedrichstraße",
    val houseNumber: String = "42",
    val postalCode: String = "10117",
    val city: String = "Berlin",
    val floorOrNote: String = "3. OG, Hinterhaus",
    val phone: String = "+49 170 1234567"
) {
    val fullStreet: String get() = "$street $houseNumber"
    val fullAddress: String get() = "$street $houseNumber, $postalCode $city"
}

data class Order(
    val id: String,
    val restaurantId: String,
    val restaurantName: String,
    val restaurantImageRes: Int,
    val items: List<CartItem>,
    val subtotal: Double,
    val deliveryFee: Double,
    val tip: Double = 0.0,
    val total: Double,
    val address: DeliveryAddress,
    val paymentMethod: PaymentMethod,
    var status: OrderStatus = OrderStatus.PENDING,
    val estimatedDeliveryMinutes: Int = 28,
    val createdAt: Long = System.currentTimeMillis()
)
