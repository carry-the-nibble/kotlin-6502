package types

import kotlin.experimental.and
import kotlin.experimental.or
import kotlin.experimental.xor

data class Byte8(private val value: Int) {

    init {
        require(value in 0..255) { "Value must be between 0 and 255. Now is $value" }
    }

    constructor(b: Byte) : this(b.toInt() and 0xff)

    infix fun and(other: Byte8): Byte8 {
        return Byte8(value.toByte() and other.value.toByte())
    }

    infix fun or(other: Byte8): Byte8 {
        return Byte8(value.toByte() or other.value.toByte())
    }

    infix fun xor(other: Byte8): Byte8 {
        return Byte8(value.toByte() xor other.value.toByte())
    }

    infix fun shl(n: Int): Byte8 {
        return Byte8((value shl n) and UNSIGNED_MASK)
    }

    infix fun shr(n: Int): Byte8 {
        return Byte8((value and UNSIGNED_MASK) shr n)
    }

    operator fun not(): Byte8 =
        Byte8(value.inv() and UNSIGNED_MASK)

    operator fun plus(other: Byte8): Byte8 =
        Byte8((value + other.value) and UNSIGNED_MASK)

    fun getByte(): Byte = value.toByte()
    fun getShort(): Short = value.toShort()
    fun getInt(): Int = value

    fun toBinaryString(): String {
        return value
            .toString(2)
            .chunked(4)
            .joinToString(" ")
    }

    companion object {
        const val UNSIGNED_MASK = 0xFF
        val ZERO = Byte8(0)
        val ONE = Byte8(1)
    }
}