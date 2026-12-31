package pl.retro.modules

import pl.retro.modules.Clock.ticks

object Clock {
    var ticks: Long = 0

    fun tick() {
        ticks++
    }

    fun reset() {
        ticks = 0
    }

    fun currentValue(): Long = ticks
}