package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8

class LDX(private val addressingMode: EAdressingMode) : Instruction {

    override fun execute(mem: Memory, cpu: CPU): Long {
        var cycles = getExpectedCycles()

        when (addressingMode) {
            EAdressingMode.Immediate -> {
                CPU.X = immediateValue(mem, cpu)
            }
            EAdressingMode.ZeroPage -> {
                CPU.X = zeroPageValue(mem, cpu)
            }
            EAdressingMode.ZeroPageY -> {
                CPU.X = zeroPageYValue(mem, cpu)
            }
            EAdressingMode.Absolute -> {
                CPU.X = absoluteValue(mem, cpu)
            }
            EAdressingMode.AbsoluteY -> {
                val value = absoluteYValue(mem, cpu)
                CPU.X = value.first

                if (value.second) {
                    cycles++
                }
            }
            EAdressingMode.AbsoluteX,
            EAdressingMode.IndirectX,
            EAdressingMode.IndirectY,
            EAdressingMode.ZeroPageX,
            EAdressingMode.Implied->
                throw IllegalArgumentException("LDX doesn't support $addressingMode")
        }

        CPU.setZN(CPU.X)

        return cycles
    }

    fun getExpectedCycles(): Long {
        return when (addressingMode) {
            EAdressingMode.Immediate -> 2
            EAdressingMode.ZeroPage  -> 3
            EAdressingMode.ZeroPageY -> 4
            EAdressingMode.Absolute  -> 4
            EAdressingMode.AbsoluteY -> 4
            EAdressingMode.AbsoluteX,
            EAdressingMode.IndirectX,
            EAdressingMode.IndirectY,
            EAdressingMode.ZeroPageX,
            EAdressingMode.Implied
                -> throw IllegalArgumentException("LDX doesn't support $addressingMode")
        }
    }

    companion object {
        val LDX_IMMEDIATE = Byte8(0xA2)
        val LDX_ZERO_PAGE = Byte8(0xA6)
        val LDX_ZERO_PAGE_Y = Byte8(0xB6)
        val LDX_ABSOLUTE = Byte8(0xAE)
        val LDX_ABSOLUTE_Y = Byte8(0xBE)
    }
}