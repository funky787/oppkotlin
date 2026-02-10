package orders

sealed class PaymentMethod {
    data class Card(val maskedNumber: String) : PaymentMethod()
    data class CashOnDelivery(val receiverName: String) : PaymentMethod()
    object SBP : PaymentMethod()
}