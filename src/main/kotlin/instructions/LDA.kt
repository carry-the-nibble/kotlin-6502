package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8

class LDA(private val addressingMode: EAdressingMode) : Instruction {

    override fun execute(mem: Memory, cpu: CPU): Long {
        var cycles = getExpectedCycles()

        when (addressingMode) {
            EAdressingMode.Immediate -> {
                CPU.A = immediateValue(mem, cpu)
            }
            EAdressingMode.ZeroPage -> {
                CPU.A = zeroPageValue(mem, cpu)
            }
            EAdressingMode.ZeroPageX -> {
                CPU.A = zeroPageXValue(mem, cpu)
            }
            EAdressingMode.Absolute -> {
                CPU.A = absoluteValue(mem, cpu)
            }
            EAdressingMode.AbsoluteX -> {
                val value = absoluteXValue(mem, cpu)
                CPU.A = value.first
                if (value.second) {
                    cycles++
                }
            }
            EAdressingMode.AbsoluteY -> {
                val value = absoluteYValue(mem, cpu)
                CPU.A = value.first

                if (value.second) {
                    cycles++
                }
            }
            EAdressingMode.IndirectX -> {
                CPU.A = indirectXValue(mem, cpu)
            }
            EAdressingMode.IndirectY -> {
                val value = indirectYValue(mem, cpu)
                CPU.A = value.first

                if (value.second) {
                    cycles++
                }
            }
            EAdressingMode.ZeroPageY,
            EAdressingMode.Implied ->
                throw IllegalArgumentException("LDA doesn't support $addressingMode")
        }

        CPU.setZN(CPU.A)

        return cycles
    }

    fun getExpectedCycles(): Long {
        return when (addressingMode) {
            EAdressingMode.Immediate -> 2
            EAdressingMode.ZeroPage  -> 3
            EAdressingMode.ZeroPageX -> 4
            EAdressingMode.Absolute  -> 4
            EAdressingMode.AbsoluteX -> 4
            EAdressingMode.AbsoluteY -> 4
            EAdressingMode.IndirectX -> 6
            EAdressingMode.IndirectY -> 5
            EAdressingMode.ZeroPageY,
            EAdressingMode.Implied ->
                throw IllegalArgumentException("LDA doesn't support $addressingMode")
        }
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