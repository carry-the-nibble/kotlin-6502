package pl.retro.instructions

import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8
import types.Word16

interface Instruction {
    fun execute()

    fun pageHasChanged(b1: Int, b2: Int): Boolean {
        return (b1 and 0xFF00) != (b2 and 0xFF00)
    }

    fun tickIfPageHasChanged(b1: Int, b2: Int) {
        if (pageHasChanged(b1, b2)) {
            // dummy read: base high byte with the un-carried low byte of the target address
            val address = (b1 and 0xFF00) or (b2 and 0x00FF)
            Memory[address]
        }
    }
    fun wrapWordAround(value: Int) = value and 0xFFFF
    fun wrapByteAround(value: Int) = value and 0xFF

    fun immediateValue(): Byte8 = CPU.fetchByte()
    fun zeroPageValue(): Byte8 {
        val address = CPU.fetchByte()
        return Memory[address.getInt()]
    }
    fun zeroPageXValue(): Byte8 {
        val b = CPU.fetchByte()
        // dummy read of the zero-page operand address, before X is added (1 cycle on real 6502)
        Memory[b.getInt()]
        val address = b + CPU.X
        return Memory[address.getInt()]
    }
    fun zeroPageYValue(): Byte8 {
        val b = CPU.fetchByte()
        // dummy read of the zero-page operand address, before Y is added (1 cycle on real 6502)
        Memory[b.getInt()]
        val address = b + CPU.Y
        return Memory[address.getInt()]
    }

    fun absoluteValue(): Byte8 {
        val low = CPU.fetchByte()
        val high = CPU.fetchByte()

        return Memory[Word16(low, high).getInt()]
    }
    fun absoluteXValue(): Byte8 {
        val low = CPU.fetchByte()
        val high = CPU.fetchByte()
        val base = Word16(low, high).getInt()
        val address = base + CPU.X.getInt()
        tickIfPageHasChanged(base, address)

        return Memory[address]
    }
    fun absoluteYValue(): Byte8 {
        val low = CPU.fetchByte()
        val high = CPU.fetchByte()
        val base = Word16(low, high).getInt()
        val address = base + CPU.Y.getInt()
        tickIfPageHasChanged(base, address)

        return Memory[address]
    }
    fun indirectXValue(): Byte8 {
        val operand = CPU.fetchByte()
        // dummy read of the zero-page operand address, before X is added (1 cycle on real 6502)
        Memory[operand.getInt()]
        val pointer = (operand + CPU.X).getInt()

        val low = Memory[pointer]
        val high = Memory[wrapByteAround(pointer + 1)]

        val address = Word16(low, high).getInt()

        return Memory[address]
    }
    fun indirectYValue(): Byte8 {
        val pointer = CPU.fetchByte().getInt()

        val low = Memory[pointer]
        val high = Memory[wrapByteAround(pointer + 1)]

        val base = Word16(low, high).getInt()
        val address = wrapWordAround(base + CPU.Y.getInt())
        tickIfPageHasChanged(base, address)

        return Memory[address]
    }
}