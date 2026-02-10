package users

abstract class User(
    val id: String,
    val name: String
) {
    abstract val role: UserRole


    private var _isBlocked: Boolean = false

    fun isBlocked(): Boolean = _isBlocked

    fun block() { _isBlocked = true }
    fun unblock() { _isBlocked = false }

    override fun toString(): String = "${role.name}($id, $name, blocked=${_isBlocked})"
}