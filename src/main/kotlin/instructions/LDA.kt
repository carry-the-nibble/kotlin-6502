package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.EAddressingMode
import types.Byte8

class LDA(private val addressingMode: EAddressingMode) : Instruction {

    override fun execute() {
        when (addressingMode) {
            EAddressingMode.Immediate -> {
                CPU.A = immediateValue()
            }
            EAddressingMode.ZeroPage -> {
                CPU.A = zeroPageValue()
            }
            EAddressingMode.ZeroPageX -> {
                CPU.A = zeroPageXValue()
            }
            EAddressingMode.Absolute -> {
                CPU.A = absoluteValue()
            }
            EAddressingMode.AbsoluteX -> {
                val value = absoluteXValue()
                CPU.A = value
            }
            EAddressingMode.AbsoluteY -> {
                val value = absoluteYValue()
                CPU.A = value
            }
            EAddressingMode.IndirectX -> {
                CPU.A = indirectXValue()
            }
            EAddressingMode.IndirectY -> {
                val value = indirectYValue()
                CPU.A = value
            }
            EAddressingMode.ZeroPageY,
            EAddressingMode.Implied ->
                throw IllegalArgumentException("LDA doesn't support $addressingMode")
        }

        CPU.setZN(CPU.A)
    }

    companion object {
        val LDA_IMMEDIATE_0xA9 = Byte8(0xA9)
        val LDA_ZERO_PAGE_0xA5 = Byte8(0xA5)
        val LDA_ZERO_PAGE_X_0xB5 = Byte8(0xB5)
        val LDA_ABSOLUTE_0xAD = Byte8(0xAD)
        val LDA_ABSOLUTE_X_0xBD = Byte8(0xBD)
        val LDA_ABSOLUTE_Y_0xB9 = Byte8(0xB9)
        val LDA_INDIRECT_X_0xA1 = Byte8(0xA1)
        val LDA_INDIRECT_Y_0xB1 = Byte8(0xB1)
    }
}