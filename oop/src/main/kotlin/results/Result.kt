package results

sealed class Result<out T> {
    data class Ok<T>(val value: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
}