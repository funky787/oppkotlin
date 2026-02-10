package models

import kotlin.math.roundToLong

@JvmInline
value class Money(private val cents: Long) {
    init {
        require(cents >= 0) { "Money cannot be negative" }
    }

    fun plus(other: Money): Money = Money(this.cents + other.cents)
    fun times(multiplier: Int): Money {
        require(multiplier >= 0) { "Multiplier must be >= 0" }
        return Money(this.cents * multiplier)
    }

    fun asCents(): Long = cents

    override fun toString(): String {
        val rub = cents / 100
        val kop = cents % 100
        return "%d.%02d ₽".format(rub, kop)
    }

    companion object {
        fun rub(amount: Double): Money {
            require(amount >= 0.0) { "Amount must be >= 0" }
            return Money((amount * 100.0).roundToLong())
        }
    }
}