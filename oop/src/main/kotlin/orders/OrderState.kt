package orders

enum class OrderState {
    NEW,
    PAID,
    PACKED,
    SHIPPED,
    DELIVERED,
    CANCELED
}