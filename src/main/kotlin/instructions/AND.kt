package pl.retro.instructions

import pl.retro.instructions.EAdressingMode.*
import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8

class AND(private val addressingMode: EAdressingMode) : Instruction {

    override fun execute(mem: Memory, cpu: CPU): Long {
        var cycles = getExpectedCycles()

        when (addressingMode) {
            Immediate -> {
                val value = immediateValue(mem, cpu)
                CPU.A = CPU.A.and(value)
            }
            ZeroPage -> {
                val value = zeroPageValue(mem, cpu)
                CPU.A = CPU.A.and(value)
            }
            ZeroPageX -> {
                val value = zeroPageValue(mem, cpu)
                CPU.A = CPU.A.and(value)
            }
            Absolute -> {
                val value = absoluteValue(mem, cpu)
                CPU.A = CPU.A.and(value)
            }
            AbsoluteX -> {
                val value = absoluteXValue(mem, cpu)
                CPU.A = CPU.A.and(value.first)

                if (value.second) {
                    cycles++
                }
            }
            AbsoluteY -> {
                val value = absoluteYValue(mem, cpu)
                CPU.A = CPU.A.and(value.first)

                if (value.second) {
                    cycles++
                }
            }
            IndirectX -> {
                val value = indirectXValue(mem, cpu)
                CPU.A = CPU.A.and(value)
            }
            IndirectY -> {
                val value = indirectYValue(mem, cpu)
                CPU.A = CPU.A.and(value.first)

                if (value.second) {
                    cycles++
                }
            }
            ZeroPageY,
            Implied-> throw IllegalArgumentException("AND doesn't support $addressingMode")
        }

        CPU.setZN(CPU.A)

        return cycles
    }

    fun getExpectedCycles(): Long {
        return when (addressingMode) {
            Immediate -> 2
            ZeroPage -> 3
            ZeroPageX -> 4
            Absolute -> 4
            AbsoluteX -> 4
            AbsoluteY -> 4
            IndirectX -> 6
            IndirectY  -> 5
            ZeroPageY,
            Implied -> throw IllegalArgumentException("AND doesn't support $addressingMode")

        }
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