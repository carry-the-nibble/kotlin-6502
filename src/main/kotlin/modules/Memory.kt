package pl.retro.modules

import types.Byte8

object Memory {
    val data = Array(1024 * 64) { Byte8.ZERO }

    fun clear() {
        data.fill(Byte8.ZERO)
    }

    operator fun get(address: Int): Byte8 = data[address]
    operator fun set(address: Int, value: Byte8) = run { data[address] = value }
}