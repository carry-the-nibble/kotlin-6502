package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8
import types.Word16

class LDA(private val adressingMode: EAdressingMode) : Instruction {

    fun execute(mem: Memory, cpu: CPU): Long {
        var cycles = getExpectedCycles()

        when (adressingMode) {
            EAdressingMode.Immediate -> {
                CPU.A = cpu.fetchByte(mem)
            }
            EAdressingMode.ZeroPage -> {
                val address = cpu.fetchByte(mem)
                CPU.A = mem[address.getInt()]
            }
            EAdressingMode.ZeroPageX -> {
                val b = CPU.fetchByte(mem)
                val address = b + CPU.X
                CPU.A = mem[address.getInt()]
            }
            EAdressingMode.Absolute -> {
                val low = CPU.fetchByte(mem)
                val high = CPU.fetchByte(mem)

                CPU.A = mem[Word16(low, high).getInt()]
            }
            EAdressingMode.AbsoluteX -> {
                val low = CPU.fetchByte(mem)
                val high = CPU.fetchByte(mem)
                val base = Word16(low, high).getInt()
                val address = base + CPU.X.getInt()

                CPU.A = Memory[address]

                if (pageHasChanged(base, address)) {
                    cycles++
                }
            }
            EAdressingMode.AbsoluteY -> {
                val low = CPU.fetchByte(mem)
                val high = CPU.fetchByte(mem)
                val base = Word16(low, high).getInt()
                val address = base + CPU.Y.getInt()

                CPU.A = Memory[address]

                if (pageHasChanged(base, address)) {
                    cycles++
                }
            }
            EAdressingMode.IndirectX -> {
                val operand = CPU.fetchByte(mem)
                val pointer = (operand + CPU.X).getInt()

                val low = Memory[pointer]
                val high = Memory[wrapByteAround(pointer + 1)]

                val address = Word16(low, high).getInt()
                CPU.A = Memory[address]
            }
            EAdressingMode.IndirectY -> {
                val pointer = CPU.fetchByte(mem).getInt()

                val low = Memory[pointer]
                val high = Memory[wrapByteAround(pointer + 1)]

                val base = Word16(low, high).getInt()
                val address = wrapWordAround(base + CPU.Y.getInt())

                CPU.A = Memory[address]

                if (pageHasChanged (base, address)) {
                    cycles++
                }
            }
        }

        CPU.setZN(CPU.A)

        return cycles
    }
    fun wrapWordAround(value: Int) = value and 0xFFFF
    fun wrapByteAround(value: Int) = value and 0xFF

    fun pageHasChanged(b1: Int, b2: Int) =
        (b1 and HIGH_BYTE_MASK) != (b2 and HIGH_BYTE_MASK)

    fun getExpectedBytes(): Int {
        return when (adressingMode) {
            EAdressingMode.Immediate -> 1
            EAdressingMode.ZeroPage  -> 1
            EAdressingMode.ZeroPageX -> 1
            EAdressingMode.Absolute  -> 2
            EAdressingMode.AbsoluteX -> 2
            EAdressingMode.AbsoluteY -> 2
            EAdressingMode.IndirectX -> 1
            EAdressingMode.IndirectY -> 1
        }
    }

    fun getExpectedCycles(): Long {
        return when (adressingMode) {
            EAdressingMode.Immediate -> 2
            EAdressingMode.ZeroPage  -> 3
            EAdressingMode.ZeroPageX -> 4
            EAdressingMode.Absolute  -> 4
            EAdressingMode.AbsoluteX -> 4
            EAdressingMode.AbsoluteY -> 4
            EAdressingMode.IndirectX -> 6
            EAdressingMode.IndirectY -> 5
        }
    }

    companion object {
        val LDA_IMMEDIATE = Byte8(0xA9)
        val LDA_ZERO_PAGE = Byte8(0xA5)
        val LDA_ZERO_PAGE_X = Byte8(0xB5)
        val LDA_ABSOLUTE = Byte8(0xAD)
        val LDA_ABSOLUTE_X = Byte8(0xBD)
        val LDA_ABSOLUTE_Y = Byte8(0xB9)
        val LDA_INDIRECT_X = Byte8(0xA1)
        val LDA_INDIRECT_Y = Byte8(0xB1)

        val HIGH_BYTE_MASK = 0xFF00
    }
}