package pl.retro.instructions

import pl.retro.modules.EAddressingMode.*
import pl.retro.modules.CPU
import pl.retro.modules.EAddressingMode
import types.Byte8

class ORA(private val addressingMode: EAddressingMode) : Instruction {

    override fun execute() {
        when (addressingMode) {
            Immediate -> {
                val value = immediateValue()
                CPU.A = CPU.A.or(value)
            }
            ZeroPage -> {
                val value = zeroPageValue()
                CPU.A = CPU.A.or(value)
            }
            ZeroPageX -> {
                val value = zeroPageXValue()
                CPU.A = CPU.A.or(value)
            }
            Absolute -> {
                val value = absoluteValue()
                CPU.A = CPU.A.or(value)
            }
            AbsoluteX -> {
                val value = absoluteXValue()
                CPU.A = CPU.A.or(value)
            }
            AbsoluteY -> {
                val value = absoluteYValue()
                CPU.A = CPU.A.or(value)
            }
            IndirectX -> {
                val value = indirectXValue()
                CPU.A = CPU.A.or(value)
            }
            IndirectY -> {
                val value = indirectYValue()
                CPU.A = CPU.A.or(value)
            }
            ZeroPageY,
            Implied-> throw IllegalArgumentException("ORA doesn't support $addressingMode")
        }

        CPU.setZN(CPU.A)
    }

    companion object {
        val ORA_IMMEDIATE = Byte8(0x09)
        val ORA_ZERO_PAGE = Byte8(0x05)
        val ORA_ZERO_PAGE_X = Byte8(0x15)
        val ORA_ABSOLUTE = Byte8(0x0D)
        val ORA_ABSOLUTE_X = Byte8(0x1D)
        val ORA_ABSOLUTE_Y = Byte8(0x19)
        val ORA_INDIRECT_X = Byte8(0x01)
        val ORA_INDIRECT_Y = Byte8(0x11)
    }
}