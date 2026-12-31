package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.EAddressingMode
import types.Byte8

class LDX(private val addressingMode: EAddressingMode) : Instruction {

    override fun execute() {
        when (addressingMode) {
            EAddressingMode.Immediate -> {
                CPU.X = immediateValue()
            }
            EAddressingMode.ZeroPage -> {
                CPU.X = zeroPageValue()
            }
            EAddressingMode.ZeroPageY -> {
                CPU.X = zeroPageYValue()
            }
            EAddressingMode.Absolute -> {
                CPU.X = absoluteValue()
            }
            EAddressingMode.AbsoluteY -> {
                val value = absoluteYValue()
                CPU.X = value
            }
            EAddressingMode.AbsoluteX,
            EAddressingMode.IndirectX,
            EAddressingMode.IndirectY,
            EAddressingMode.ZeroPageX,
            EAddressingMode.Implied->
                throw IllegalArgumentException("LDX doesn't support $addressingMode")
        }

        CPU.setZN(CPU.X)
    }

    companion object {
        val LDX_IMMEDIATE = Byte8(0xA2)
        val LDX_ZERO_PAGE = Byte8(0xA6)
        val LDX_ZERO_PAGE_Y = Byte8(0xB6)
        val LDX_ABSOLUTE = Byte8(0xAE)
        val LDX_ABSOLUTE_Y = Byte8(0xBE)
    }
}