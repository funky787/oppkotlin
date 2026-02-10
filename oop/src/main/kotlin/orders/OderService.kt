package orders

import results.Result
import users.Admin
import users.Customer
import users.User

interface OrderService {
    fun createOrder(customer: Customer): Result<Order>
    fun addItem(actor: User, order: Order, item: OrderItem): Result<Unit>
    fun pay(actor: User, order: Order, method: PaymentMethod): Result<Unit>
    fun advance(actor: User, order: Order): Result<Unit>
    fun cancel(actor: User, order: Order, reason: String): Result<Unit>
}

class DefaultOrderService : OrderService {

    override fun createOrder(customer: Customer): Result<Order> {
        if (customer.isBlocked()) return Result.Error("Customer is blocked")
        val order = Order(orderId = "ORD-${System.currentTimeMillis()}", customer = customer)
        return Result.Ok(order)
    }

    override fun addItem(actor: User, order: Order, item: OrderItem): Result<Unit> {
        if (actor.isBlocked()) return Result.Error("Actor is blocked")
        return try {

            when (actor) {
                is Customer -> {
                    if (actor.id != order.customer.id) return Result.Error("Customer can edit only own order")
                    order.addItem(item)
                    Result.Ok(Unit)
                }
                is Admin -> {

                    order.addItem(item)
                    Result.Ok(Unit)
                }
                else -> Result.Error("Unknown actor type")
            }
        } catch (e: IllegalArgumentException) {
            Result.Error(e.message ?: "Invalid operation")
        }
    }

    override fun pay(actor: User, order: Order, method: PaymentMethod): Result<Unit> {
        if (actor.isBlocked()) return Result.Error("Actor is blocked")
        return try {
            if (actor is Customer && actor.id != order.customer.id) return Result.Error("Customer can pay only own order")
            order.pay(method)
            Result.Ok(Unit)
        } catch (e: IllegalArgumentException) {
            Result.Error(e.message ?: "Invalid operation")
        }
    }

    override fun advance(actor: User, order: Order): Result<Unit> {
        if (actor.isBlocked()) return Result.Error("Actor is blocked")


        if (actor is Customer) return Result.Error("Customer cannot advance logistics states")

        return try {
            when (order.state) {
                OrderState.PAID -> order.pack()
                OrderState.PACKED -> order.ship()
                OrderState.SHIPPED -> order.deliver()
                OrderState.NEW -> return Result.Error("Order must be paid before advancing")
                OrderState.DELIVERED -> return Result.Error("Order already delivered")
                OrderState.CANCELED -> return Result.Error("Order canceled")
            }
            Result.Ok(Unit)
        } catch (e: IllegalArgumentException) {
            Result.Error(e.message ?: "Invalid operation")
        }
    }

    override fun cancel(actor: User, order: Order, reason: String): Result<Unit> {
        if (actor.isBlocked()) return Result.Error("Actor is blocked")
        return try {

            when (actor) {
                is Customer -> {
                    if (actor.id != order.customer.id) return Result.Error("Customer can cancel only own order")
                    order.cancel(reason)
                }
                is Admin -> order.cancel(reason)
                else -> return Result.Error("Unknown actor type")
            }
            Result.Ok(Unit)
        } catch (e: IllegalArgumentException) {
            Result.Error(e.message ?: "Invalid operation")
        }
    }
}