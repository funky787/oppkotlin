package models

data class Addres(
    val city: String,
    val street: String,
    val house: String,
    val apartment: String? = null
)