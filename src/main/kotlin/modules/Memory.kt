package pl.retro.modules

import types.Byte8

object Memory {
    val data = Array(1024 * 64) { Byte8.ZERO }

    fun clear() {
        data.fill(Byte8.ZERO)
    }

    operator fun get(PC: Int): Byte8 = data[PC]
    operator fun set(PC: Int, value: Byte8) = run { data[PC] = value }
}