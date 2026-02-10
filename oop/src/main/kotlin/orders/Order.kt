package orders

import models.Money
import users.Customer

class Order(
    val orderId: String,
    val customer: Customer
) {
    private val items: MutableList<OrderItem> = mutableListOf()
    private var payment: PaymentMethod? = null

    var state: OrderState = OrderState.NEW
        private set

    fun addItem(item: OrderItem) {
        require(state == OrderState.NEW) { "Can add items only in NEW state" }
        items.add(item)
    }

    fun getItems(): List<OrderItem> = items.toList()

    fun total(): Money = items.fold(Money.rub(0.0)) { acc, i -> acc.plus(i.lineTotal()) }

    fun pay(method: PaymentMethod) {
        require(state == OrderState.NEW) { "Can pay only in NEW state" }
        require(items.isNotEmpty()) { "Cannot pay empty order" }
        payment = method
        state = OrderState.PAID
    }

    fun pack() {
        require(state == OrderState.PAID) { "Can pack only in PAID state" }
        state = OrderState.PACKED
    }

    fun ship() {
        require(state == OrderState.PACKED) { "Can ship only in PACKED state" }
        state = OrderState.SHIPPED
    }

    fun deliver() {
        require(state == OrderState.SHIPPED) { "Can deliver only in SHIPPED state" }
        state = OrderState.DELIVERED
    }

    fun cancel(reason: String) {
        require(state != OrderState.DELIVERED) { "Cannot cancel delivered order" }
        require(state != OrderState.CANCELED) { "Already canceled" }

        state = OrderState.CANCELED
    }

    override fun toString(): String {
        return "Order(id=$orderId, customer=${customer.name}, state=$state, items=${items.size}, total=${total()})"
    }
}