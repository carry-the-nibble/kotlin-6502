package types

import kotlin.experimental.and
import kotlin.experimental.or
import kotlin.experimental.xor

data class Word16(private val value: Int) {
    init {
        require(value in 0..65535) { "Value must be between 0 and 65535" }
    }

    constructor(b: Short) :
            this(b.toInt() and UNSIGNED_MASK)

    constructor(low: Byte8, high: Byte8) :
            this((high.getInt() shl 8) or low.getInt())

    infix fun and(other: Word16): Word16 {
        return Word16(value.toShort() and other.value.toShort())
    }

    infix fun or(other: Word16): Word16 {
        return Word16(value.toShort() or other.value.toShort())
    }

    infix fun xor(other: Word16): Word16 {
        return Word16(value.toShort() xor other.value.toShort())
    }

    infix fun shl(n: Int): Word16 {
        return Word16((value shl n) and UNSIGNED_MASK)
    }

    infix fun shr(n: Int): Word16 {
        return Word16((value and UNSIGNED_MASK) shr n)
    }

    operator fun not(): Word16 = Word16(value.inv() and UNSIGNED_MASK)

    fun getInt(): Int = value

    fun toLittleEndian(): Word16 {
        return Word16(((value and 0xFF) shl 8) or (value shr 8))
    }

    fun toBinaryString(): String {
        return value
            .toString(2)
            .chunked(4)
            .joinToString(" ")
    }

    companion object {
        const val UNSIGNED_MASK = 0xFFFF;
    }
}