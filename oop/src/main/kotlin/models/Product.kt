package models

data class Product(
    val sku: String,
    val title: String,
    val price: Money
)