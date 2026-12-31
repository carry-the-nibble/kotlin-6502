package pl.retro.instructions

import pl.retro.modules.EAddressingMode.*
import pl.retro.modules.CPU
import pl.retro.modules.EAddressingMode
import types.Byte8

class AND(private val addressingMode: EAddressingMode) : Instruction {

    override fun execute() {
        when (addressingMode) {
            Immediate -> {
                val value = immediateValue()
                CPU.A = CPU.A.and(value)
            }
            ZeroPage -> {
                val value = zeroPageValue()
                CPU.A = CPU.A.and(value)
            }
            ZeroPageX -> {
                val value = zeroPageXValue()
                CPU.A = CPU.A.and(value)
            }
            Absolute -> {
                val value = absoluteValue()
                CPU.A = CPU.A.and(value)
            }
            AbsoluteX -> {
                val value = absoluteXValue()
                CPU.A = CPU.A.and(value)
            }
            AbsoluteY -> {
                val value = absoluteYValue()
                CPU.A = CPU.A.and(value)
            }
            IndirectX -> {
                val value = indirectXValue()
                CPU.A = CPU.A.and(value)
            }
            IndirectY -> {
                val value = indirectYValue()
                CPU.A = CPU.A.and(value)
            }
            ZeroPageY,
            Implied-> throw IllegalArgumentException("AND doesn't support $addressingMode")
        }

        CPU.setZN(CPU.A)
    }

    companion object {
        val AND_IMMEDIATE = Byte8(0x29)
        val AND_ZERO_PAGE = Byte8(0x25)
        val AND_ZERO_PAGE_X = Byte8(0x35)
        val AND_ABSOLUTE = Byte8(0x2D)
        val AND_ABSOLUTE_X = Byte8(0x3D)
        val AND_ABSOLUTE_Y = Byte8(0x39)
        val AND_INDIRECT_X = Byte8(0x21)
        val AND_INDIRECT_Y = Byte8(0x31)
    }
}