package users

class Admin(
    id: String,
    name: String
) : User(id, name) {
    override val role: UserRole = UserRole.ADMIN
}