package pl.retro.modules

import types.Byte8
import types.Word16

object CPU {
    /** program counter **/
    var PC: Int = 0
    /** stack pointer **/
    var SP: Word16 = Word16(0x0100)

    // registers
    var A : Byte8 = Byte8(0)
    var X : Byte8 = Byte8(0)
    var Y : Byte8 = Byte8(0)

    // flags
    var C : Byte8 = Byte8(0)
    var Z : Byte8 = Byte8(0)
    var I : Byte8 = Byte8(0)
    var D : Byte8 = Byte8(0)
    var B : Byte8 = Byte8(0)
    var V : Byte8 = Byte8(0)
    var N : Byte8 = Byte8(0)

    fun reset() {
        PC = 0xFFFC
        SP = Word16(0x0100)

        clearRegisters()
        clearFlags()
    }

    fun clearRegisters() {
        A = Byte8(0)
        X = Byte8(0)
        Y = Byte8(0)
    }

    fun clearFlags() {
        C = Byte8(0)
        Z = Byte8(0)
        I = Byte8(0)
        D = Byte8(0)
        B = Byte8(0)
        V = Byte8(0)
        N = Byte8(0)
    }

    fun fetchByte(): Byte8 {
        return Memory[PC].also { PC++ }
    }

    fun execute() {
        val code = fetchByte()
        val operation = Opcodes[code]
        val instruction = operation
            ?: throw IllegalStateException("Unknown opcode: 0x%02X".format(code.getInt()))
        instruction.execute()
    }

    fun setZN(value: Byte8) {
        Z = if (value == Byte8.ZERO) Byte8.ONE else Byte8.ZERO

        // check 7-th bit value
        N = value shr 7
    }
}