package pl.retro.modules

import pl.retro.instructions.AND
import pl.retro.instructions.AND.Companion.AND_ABSOLUTE
import pl.retro.instructions.AND.Companion.AND_ABSOLUTE_X
import pl.retro.instructions.AND.Companion.AND_ABSOLUTE_Y
import pl.retro.instructions.AND.Companion.AND_IMMEDIATE
import pl.retro.instructions.AND.Companion.AND_INDIRECT_X
import pl.retro.instructions.AND.Companion.AND_INDIRECT_Y
import pl.retro.instructions.AND.Companion.AND_ZERO_PAGE
import pl.retro.instructions.AND.Companion.AND_ZERO_PAGE_X
import pl.retro.instructions.EAdressingMode
import pl.retro.instructions.EAdressingMode.Absolute
import pl.retro.instructions.EAdressingMode.AbsoluteX
import pl.retro.instructions.EAdressingMode.AbsoluteY
import pl.retro.instructions.EAdressingMode.Immediate
import pl.retro.instructions.EAdressingMode.IndirectX
import pl.retro.instructions.EAdressingMode.IndirectY
import pl.retro.instructions.EAdressingMode.ZeroPage
import pl.retro.instructions.EAdressingMode.ZeroPageX
import pl.retro.instructions.LDA
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE_0xAD
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE_X_0xBD
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE_Y_0xB9
import pl.retro.instructions.LDA.Companion.LDA_IMMEDIATE_0xA9
import pl.retro.instructions.LDA.Companion.LDA_INDIRECT_X_0xA1
import pl.retro.instructions.LDA.Companion.LDA_INDIRECT_Y_0xB1
import pl.retro.instructions.LDA.Companion.LDA_ZERO_PAGE_0xA5
import pl.retro.instructions.LDA.Companion.LDA_ZERO_PAGE_X_0xB5
import pl.retro.instructions.LDX
import pl.retro.instructions.LDX.Companion.LDX_ABSOLUTE
import pl.retro.instructions.LDX.Companion.LDX_ABSOLUTE_Y
import pl.retro.instructions.LDX.Companion.LDX_IMMEDIATE
import pl.retro.instructions.LDX.Companion.LDX_ZERO_PAGE
import pl.retro.instructions.LDX.Companion.LDX_ZERO_PAGE_Y
import pl.retro.instructions.LDY
import pl.retro.instructions.LDY.Companion.LDY_ABSOLUTE
import pl.retro.instructions.LDY.Companion.LDY_ABSOLUTE_X
import pl.retro.instructions.LDY.Companion.LDY_IMMEDIATE
import pl.retro.instructions.LDY.Companion.LDY_ZERO_PAGE
import pl.retro.instructions.LDY.Companion.LDY_ZERO_PAGE_X
import types.Byte8

object Opcodes {
    private val opcodes = mapOf(
        LDA_IMMEDIATE_0xA9 to LDA(Immediate),
        LDA_ZERO_PAGE_0xA5 to LDA(ZeroPage),
        LDA_ZERO_PAGE_X_0xB5 to LDA(ZeroPageX),
        LDA_ABSOLUTE_0xAD to LDA(Absolute),
        LDA_ABSOLUTE_X_0xBD to LDA(AbsoluteX),
        LDA_ABSOLUTE_Y_0xB9 to LDA(AbsoluteY),
        LDA_INDIRECT_X_0xA1 to LDA(IndirectX),
        LDA_INDIRECT_Y_0xB1 to LDA(IndirectY),

        LDX_IMMEDIATE to LDX(Immediate),
        LDX_ZERO_PAGE to LDX(ZeroPage),
        LDX_ZERO_PAGE_Y to LDX(EAdressingMode.ZeroPageY),
        LDX_ABSOLUTE to LDX(Absolute),
        LDX_ABSOLUTE_Y to LDX(AbsoluteY),

        LDY_IMMEDIATE to LDY(Immediate),
        LDY_ZERO_PAGE to LDY(ZeroPage),
        LDY_ZERO_PAGE_X to LDY(ZeroPageX),
        LDY_ABSOLUTE to LDY(Absolute),
        LDY_ABSOLUTE_X to LDY(AbsoluteX),

        AND_IMMEDIATE to AND(Immediate),
        AND_ZERO_PAGE to AND(ZeroPage),
        AND_ZERO_PAGE_X to AND(ZeroPageX),
        AND_ABSOLUTE to AND(Absolute),
        AND_ABSOLUTE_X to AND(AbsoluteX),
        AND_ABSOLUTE_Y to AND(AbsoluteY),
        AND_INDIRECT_X to AND(IndirectX),
        AND_INDIRECT_Y to AND(IndirectY),
    )

    operator fun get(opcode: Byte8) = opcodes[opcode]
}