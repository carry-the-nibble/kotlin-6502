package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8

class LDY(private val addressingMode: EAdressingMode) : Instruction {

    override fun execute(mem: Memory, cpu: CPU): Long {
        var cycles = getExpectedCycles()

        when (addressingMode) {
            EAdressingMode.Immediate -> {
                CPU.Y = immediateValue(mem, cpu)
            }
            EAdressingMode.ZeroPage -> {
                CPU.Y = zeroPageValue(mem, cpu)
            }
            EAdressingMode.ZeroPageX -> {
                CPU.Y = zeroPageXValue(mem, cpu)
            }
            EAdressingMode.Absolute -> {
                CPU.Y = absoluteValue(mem, cpu)
            }
            EAdressingMode.AbsoluteX -> {
                val value = absoluteXValue(mem, cpu)
                CPU.Y = value.first

                if (value.second) {
                    cycles++
                }
            }
            EAdressingMode.AbsoluteY,
            EAdressingMode.IndirectX,
            EAdressingMode.IndirectY,
            EAdressingMode.ZeroPageY,
            EAdressingMode.Implied ->
                throw IllegalArgumentException("LDX doesn't support $addressingMode")
        }

        CPU.setZN(CPU.Y)

        return cycles
    }

    fun getExpectedCycles(): Long {
        return when (addressingMode) {
            EAdressingMode.Immediate -> 2
            EAdressingMode.ZeroPage  -> 3
            EAdressingMode.ZeroPageX -> 4
            EAdressingMode.Absolute  -> 4
            EAdressingMode.AbsoluteX -> 4
            EAdressingMode.AbsoluteY,
            EAdressingMode.IndirectX,
            EAdressingMode.IndirectY,
            EAdressingMode.ZeroPageY,
            EAdressingMode.Implied
                -> throw IllegalArgumentException("LDY doesn't support $addressingMode")
        }
    }

    companion object {
        val LDY_IMMEDIATE = Byte8(0xA0)
        val LDY_ZERO_PAGE = Byte8(0xA4)
        val LDY_ZERO_PAGE_X = Byte8(0xB4)
        val LDY_ABSOLUTE = Byte8(0xAC)
        val LDY_ABSOLUTE_X = Byte8(0xBC)
    }
}