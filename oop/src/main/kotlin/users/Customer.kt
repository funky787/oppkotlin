package users

import models.Addres

class Customer(
    id: String,
    name: String,
    val address: Addres
) : User(id, name) {
    override val role: UserRole = UserRole.CUSTOMER
}