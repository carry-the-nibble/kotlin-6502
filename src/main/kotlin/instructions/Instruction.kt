package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8
import types.Word16

interface Instruction {
    fun execute(mem: Memory, cpu: CPU): Long
    fun pageHasChanged(b1: Int, b2: Int) =
        (b1 and 0xFF00) != (b2 and 0xFF00)
    fun wrapWordAround(value: Int) = value and 0xFFFF
    fun wrapByteAround(value: Int) = value and 0xFF

    fun immediateValue(mem: Memory, cpu: CPU): Byte8 = cpu.fetchByte(mem)
    fun zeroPageValue(mem: Memory, cpu: CPU): Byte8 {
        val address = cpu.fetchByte(mem)
        return mem[address.getInt()]
    }
    fun zeroPageXValue(mem: Memory, cpu: CPU): Byte8 {
        val b = CPU.fetchByte(mem)
        val address = b + CPU.X
        return mem[address.getInt()]
    }
    fun zeroPageYValue(mem: Memory, cpu: CPU): Byte8 {
        val b = CPU.fetchByte(mem)
        val address = b + CPU.Y
        return mem[address.getInt()]
    }

    fun absoluteValue(mem: Memory, cpu: CPU): Byte8 {
        val low = CPU.fetchByte(mem)
        val high = CPU.fetchByte(mem)

        return mem[Word16(low, high).getInt()]
    }
    fun absoluteXValue(mem: Memory, cpu: CPU): Pair<Byte8, Boolean> {
        val low = CPU.fetchByte(mem)
        val high = CPU.fetchByte(mem)
        val base = Word16(low, high).getInt()
        val address = base + CPU.X.getInt()

        val value = Memory[address]
        return Pair(value, pageHasChanged(base, address))
    }
    fun absoluteYValue(mem: Memory, cpu: CPU): Pair<Byte8, Boolean> {
        val low = CPU.fetchByte(mem)
        val high = CPU.fetchByte(mem)
        val base = Word16(low, high).getInt()
        val address = base + CPU.Y.getInt()

        val value = Memory[address]
        return Pair(value, pageHasChanged(base, address))
    }
    fun indirectXValue(mem: Memory, cpu: CPU): Byte8 {
        val operand = CPU.fetchByte(mem)
        val pointer = (operand + CPU.X).getInt()

        val low = Memory[pointer]
        val high = Memory[wrapByteAround(pointer + 1)]

        val address = Word16(low, high).getInt()

        return mem[address]
    }
    fun indirectYValue(mem: Memory, cpu: CPU): Pair<Byte8, Boolean> {
        val pointer = CPU.fetchByte(mem).getInt()

        val low = Memory[pointer]
        val high = Memory[wrapByteAround(pointer + 1)]

        val base = Word16(low, high).getInt()
        val address = wrapWordAround(base + CPU.Y.getInt())

        val value = Memory[address]

        return Pair(value, pageHasChanged(base, address))
    }
}