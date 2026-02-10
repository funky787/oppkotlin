

import models.Addres
import models.Money
import models.Product
import orders.*
import results.Result
import users.Admin
import users.Customer

fun main() {
    val customer = Customer(
        id = "u1",
        name = "Артём",
        address = Addres(city = "Moskva", street = "Novatorov", house = "10", apartment = "5")
    )
    val admin = Admin(id = "a1", name = "Manager")

    val p1 = Product("SKU-1", "Клавиатура", Money.rub(3999.90))
    val p2 = Product("SKU-2", "Мышь", Money.rub(1499.00))

    val service: OrderService = DefaultOrderService()

    val order = when (val r = service.createOrder(customer)) {
        is Result.Ok -> r.value
        is Result.Error -> error(r.message)
    }

    println("Создан: $order")

    println(service.addItem(customer, order, OrderItem(p1, 1)))
    println(service.addItem(customer, order, OrderItem(p2, 2)))
    println("После добавления товаров: $order")
    println("Items: ${order.getItems()}")
    println("Total: ${order.total()}")


    println(service.pay(customer, order, PaymentMethod.Card(maskedNumber = "**** **** **** 1234")))
    println("После оплаты: $order")


    println(service.advance(admin, order))
    println("После PACKED: $order")

    println(service.advance(admin, order))
    println("После SHIPPED: $order")

    println(service.advance(admin, order))
    println("После DELIVERED: $order")


    println(service.cancel(admin, order, "Too late"))
}