package orders

import models.Money
import models.Product

data class OrderItem(
    val product: Product,
    val quantity: Int
) {
    init {
        require(quantity > 0) { "Quantity must be > 0" }
    }

    fun lineTotal(): Money = product.price.times(quantity)
}