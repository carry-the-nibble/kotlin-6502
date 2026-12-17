package pl.retro.modules

import pl.retro.instructions.EAdressingMode.Absolute
import pl.retro.instructions.EAdressingMode.AbsoluteX
import pl.retro.instructions.EAdressingMode.AbsoluteY
import pl.retro.instructions.EAdressingMode.Immediate
import pl.retro.instructions.EAdressingMode.IndirectX
import pl.retro.instructions.EAdressingMode.IndirectY
import pl.retro.instructions.EAdressingMode.ZeroPage
import pl.retro.instructions.EAdressingMode.ZeroPageX
import pl.retro.instructions.LDA
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE_X
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE_Y
import pl.retro.instructions.LDA.Companion.LDA_IMMEDIATE
import pl.retro.instructions.LDA.Companion.LDA_INDIRECT_X
import pl.retro.instructions.LDA.Companion.LDA_INDIRECT_Y
import pl.retro.instructions.LDA.Companion.LDA_ZERO_PAGE
import pl.retro.instructions.LDA.Companion.LDA_ZERO_PAGE_X
import types.Byte8

object Opcodes {
    private val opcodes = mapOf(
        LDA_IMMEDIATE to LDA(Immediate),
        LDA_ZERO_PAGE to LDA(ZeroPage),
        LDA_ZERO_PAGE_X to LDA(ZeroPageX),
        LDA_ABSOLUTE to LDA(Absolute),
        LDA_ABSOLUTE_X to LDA(AbsoluteX),
        LDA_ABSOLUTE_Y to LDA(AbsoluteY),
        LDA_INDIRECT_X to LDA(IndirectX),
        LDA_INDIRECT_Y to LDA(IndirectY)
    )

    operator fun get(opcode: Byte8) = opcodes[opcode]
}