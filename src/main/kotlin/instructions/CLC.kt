package pl.retro.instructions

import pl.retro.instructions.EAdressingMode.*
import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8

class CLC(private val adressingMode: EAdressingMode) : Instruction {

    override fun execute(mem: Memory, cpu: CPU): Long {
        var cycles = getExpectedCycles()

        when (adressingMode) {
            Implied -> {
                CPU.C = Byte8.ZERO
            }
            Immediate,
            ZeroPage,
            ZeroPageX,
            Absolute,
            AbsoluteX,
            AbsoluteY,
            IndirectX,
            IndirectY,
            ZeroPageY ->
                throw IllegalArgumentException("LDX doesn't support $adressingMode")
        }

        CPU.setZN(CPU.Y)

        return cycles
    }

    fun getExpectedCycles(): Long {
        return when (adressingMode) {
            Implied -> 2
            Immediate,
            ZeroPage,
            ZeroPageX,
            Absolute,
            AbsoluteX,
            AbsoluteY,
            IndirectX,
            IndirectY,
            ZeroPageY
                -> throw IllegalArgumentException("LDY doesn't support $adressingMode")
        }
    }

    companion object {
        val CLC_IMPLIED = Byte8(0x18)
    }
}