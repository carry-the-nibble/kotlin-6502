package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.EAddressingMode
import types.Byte8

class LDY(private val addressingMode: EAddressingMode) : Instruction {

    override fun execute() {
        when (addressingMode) {
            EAddressingMode.Immediate -> {
                CPU.Y = immediateValue()
            }
            EAddressingMode.ZeroPage -> {
                CPU.Y = zeroPageValue()
            }
            EAddressingMode.ZeroPageX -> {
                CPU.Y = zeroPageXValue()
            }
            EAddressingMode.Absolute -> {
                CPU.Y = absoluteValue()
            }
            EAddressingMode.AbsoluteX -> {
                val value = absoluteXValue()
                CPU.Y = value
            }
            EAddressingMode.AbsoluteY,
            EAddressingMode.IndirectX,
            EAddressingMode.IndirectY,
            EAddressingMode.ZeroPageY,
            EAddressingMode.Implied ->
                throw IllegalArgumentException("LDX doesn't support $addressingMode")
        }

        CPU.setZN(CPU.Y)
    }

    companion object {
        val LDY_IMMEDIATE = Byte8(0xA0)
        val LDY_ZERO_PAGE = Byte8(0xA4)
        val LDY_ZERO_PAGE_X = Byte8(0xB4)
        val LDY_ABSOLUTE = Byte8(0xAC)
        val LDY_ABSOLUTE_X = Byte8(0xBC)
    }
}