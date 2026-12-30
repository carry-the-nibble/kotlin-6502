import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import pl.retro.instructions.AND.Companion.AND_IMMEDIATE
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE_0xAD
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE_X_0xBD
import pl.retro.instructions.LDA.Companion.LDA_ABSOLUTE_Y_0xB9
import pl.retro.instructions.LDA.Companion.LDA_IMMEDIATE_0xA9
import pl.retro.instructions.LDA.Companion.LDA_INDIRECT_X_0xA1
import pl.retro.instructions.LDA.Companion.LDA_INDIRECT_Y_0xB1
import pl.retro.instructions.LDA.Companion.LDA_ZERO_PAGE_0xA5
import pl.retro.instructions.LDA.Companion.LDA_ZERO_PAGE_X_0xB5
import pl.retro.instructions.LDX.Companion.LDX_ABSOLUTE
import pl.retro.instructions.LDX.Companion.LDX_ABSOLUTE_Y
import pl.retro.instructions.LDX.Companion.LDX_IMMEDIATE
import pl.retro.instructions.LDX.Companion.LDX_ZERO_PAGE
import pl.retro.instructions.LDX.Companion.LDX_ZERO_PAGE_Y
import pl.retro.instructions.LDY.Companion.LDY_ABSOLUTE
import pl.retro.instructions.LDY.Companion.LDY_ABSOLUTE_X
import pl.retro.instructions.LDY.Companion.LDY_IMMEDIATE
import pl.retro.instructions.LDY.Companion.LDY_ZERO_PAGE
import pl.retro.instructions.LDY.Companion.LDY_ZERO_PAGE_X
import pl.retro.modules.CPU
import pl.retro.modules.Memory
import types.Byte8
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class OpcodesTest {

    @BeforeTest
    fun beforeEach() {
        CPU.reset()
    }

    @Nested
    @DisplayName("LDA - Load A register")
    inner class LDA {
        @Test
        fun LDA_IMMEDIATE_Test() {
            val value = Byte8(0x42)

            Memory[0xFFFC] = LDA_IMMEDIATE_0xA9
            Memory[0xFFFD] = value

            val cycles = CPU.execute(Memory)

            assertEquals(2, cycles)
            assertEquals(value, CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
        }

        @Test
        fun LDA_ZERO_PAGE_Test() {
            val value = Byte8(0x11)

            Memory[0x44] = value
            Memory[0xFFFC] = LDA_ZERO_PAGE_0xA5
            Memory[0xFFFD] = Byte8(0x44)

            val cycles = CPU.execute(Memory)

            assertEquals(value, CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(3, cycles)
        }

        @Test
        fun LDA_ZERO_PAGE_X_Test() {
            CPU.X = Byte8(0xF)
            Memory[0xFFFC] = LDA_ZERO_PAGE_X_0xB5
            Memory[0xFFFD] = Byte8(0x80)
            Memory[0x8F] = Byte8(0x33)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDA_ZERO_PAGE_X_WrapAround_Test() {
            CPU.X = Byte8(0xFE)

            Memory[0xFFFC] = LDA_ZERO_PAGE_X_0xB5
            Memory[0xFFFD] = Byte8(0x80)
            Memory[0x7E] = Byte8(0x33)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDA_ABSOLUTE_Test() {
            val address = 0b1110_1110_1010_1010

            Memory[address] = Byte8(0x11)
            Memory[0xFFFC] = LDA_ABSOLUTE_0xAD
            Memory[0xFFFD] = Byte8(0b1010_1010)
            Memory[0xFFFE] = Byte8(0b1110_1110)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x11), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDA_ABSOLUTE_X_Test() {
            Memory[0x2] = Byte8(0x33)
            CPU.X = Byte8(0b0000_0001)
            Memory[0xFFFC] = LDA_ABSOLUTE_X_0xBD
            Memory[0xFFFD] = Byte8(0b0000_0001)
            Memory[0xFFFE] = Byte8(0b0000_0000)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDA_ABSOLUTE_X_PageChanged_Test() {
            Memory[0x33FD] = Byte8(0x33)
            CPU.X = Byte8(0b1111_1111)
            Memory[0xFFFC] = LDA_ABSOLUTE_X_0xBD
            Memory[0xFFFD] = Byte8(0b1111_1110)
            Memory[0xFFFE] = Byte8(0b0011_0010)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(5, cycles)
        }

        @Test
        fun LDA_ABSOLUTE_Y_Test() {
            Memory[0x2] = Byte8(0x33)
            CPU.Y = Byte8(0b0000_0001)
            Memory[0xFFFC] = LDA_ABSOLUTE_Y_0xB9
            Memory[0xFFFD] = Byte8(0b0000_0001)
            Memory[0xFFFE] = Byte8(0b0000_0000)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDA_ABSOLUTE_Y_PageChanged_Test() {
            Memory[0x33FD] = Byte8(0x33)
            CPU.Y = Byte8(0b1111_1111)
            Memory[0xFFFC] = LDA_ABSOLUTE_Y_0xB9
            Memory[0xFFFD] = Byte8(0b1111_1110)
            Memory[0xFFFE] = Byte8(0b0011_0010)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(5, cycles)
        }

        @Test
        fun LDA_INDIRECT_X_Test() {
            CPU.X = Byte8(0b0011_1000) // 0011_1000 = 0x38
            Memory[0xFFFC] = LDA_INDIRECT_X_0xA1
            Memory[0xFFFD] = Byte8(0b1111_0000) // 0xF0 operand

            Memory[0x28] = Byte8(0b0011_0011) // low
            Memory[0x29] = Byte8(0b0011_1000) // high

            // address = 0011_1000_0011_0011 = 0x3833
            Memory[0x3833] = Byte8(0xAA)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0xAA), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ONE, CPU.N)
            assertEquals(6, cycles)
        }

        @Test
        fun LDA_INDIRECT_Y_Test() {
            Memory[0xFFFC] = LDA_INDIRECT_Y_0xB1

            // pointer
            Memory[0xFFFD] = Byte8(0b1111_0000) // 0xF0

            Memory[0xF0] = Byte8(0b0011_0011) // low
            Memory[0xF1] = Byte8(0b0011_1000) // high

            // address = 0011_1000_0011_0011 = 0x3833
            // base = 0x3833
            CPU.Y = Byte8(0x1)
            // address = 0x3834

            Memory[0x3834] = Byte8(0xCC) // base

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0xCC), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ONE, CPU.N)
            assertEquals(5, cycles)
        }

        @Test
        fun LDA_INDIRECT_Y_PageChanged_Test() {
            Memory[0xFFFC] = LDA_INDIRECT_Y_0xB1

            // pointer
            Memory[0xFFFD] = Byte8(0b1111_0000) // 0xF0

            Memory[0xF0] = Byte8(0b0011_0011) // low
            Memory[0xF1] = Byte8(0b0011_1000) // high

            // address = 0011_1000_0011_0011 = 0x3833
            // base = 0x3833
            CPU.Y = Byte8(0b1111_1110)
            // address = 0x3834

            Memory[0x3931] = Byte8(0xCC) // base

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0xCC), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ONE, CPU.N)
            assertEquals(6, cycles)
        }
    }

    @Nested
    @DisplayName("LDX - Load X Register")
    inner class LDX {
        @Test
        fun LDX_IMMEDIATE_Test() {
            val value = Byte8(0x42)

            Memory[0xFFFC] = LDX_IMMEDIATE
            Memory[0xFFFD] = value

            val cycles = CPU.execute(Memory)

            assertEquals(2, cycles)
            assertEquals(value, CPU.X)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
        }

        @Test
        fun LDX_ZERO_PAGE_Test() {
            val value = Byte8(0x11)

            Memory[0x44] = value
            Memory[0xFFFC] = LDX_ZERO_PAGE
            Memory[0xFFFD] = Byte8(0x44)

            val cycles = CPU.execute(Memory)

            assertEquals(value, CPU.X)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(3, cycles)
        }

        @Test
        fun LDX_ZERO_PAGE_Y_Test() {
            CPU.Y = Byte8(0xF)
            Memory[0xFFFC] = LDX_ZERO_PAGE_Y
            Memory[0xFFFD] = Byte8(0x80)
            Memory[0x8F] = Byte8(0x33)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.X)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDX_ZERO_PAGE_Y_WrapAround_Test() {
            CPU.Y = Byte8(0xFE)

            Memory[0xFFFC] = LDX_ZERO_PAGE_Y
            Memory[0xFFFD] = Byte8(0x80)
            Memory[0x7E] = Byte8(0x33)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.X)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDX_ABSOLUTE_Test() {
            val address = 0b1110_1110_1010_1010

            Memory[address] = Byte8(0x11)
            Memory[0xFFFC] = LDX_ABSOLUTE
            Memory[0xFFFD] = Byte8(0b1010_1010)
            Memory[0xFFFE] = Byte8(0b1110_1110)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x11), CPU.X)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDX_ABSOLUTE_Y_Test() {
            Memory[0x2] = Byte8(0x33)
            CPU.Y = Byte8(0b0000_0001)
            Memory[0xFFFC] = LDX_ABSOLUTE_Y
            Memory[0xFFFD] = Byte8(0b0000_0001)
            Memory[0xFFFE] = Byte8(0b0000_0000)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.X)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDX_ABSOLUTE_Y_PageChanged_Test() {
            Memory[0x33FD] = Byte8(0x33)
            CPU.Y = Byte8(0b1111_1111)
            Memory[0xFFFC] = LDX_ABSOLUTE_Y
            Memory[0xFFFD] = Byte8(0b1111_1110)
            Memory[0xFFFE] = Byte8(0b0011_0010)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.X)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(5, cycles)
        }
    }

    @Nested
    @DisplayName("LDY - Load Y Register")
    inner class LDY {
        @Test
        fun LDY_IMMEDIATE_Test() {
            val value = Byte8(0x42)

            Memory[0xFFFC] = LDY_IMMEDIATE
            Memory[0xFFFD] = value

            val cycles = CPU.execute(Memory)

            assertEquals(2, cycles)
            assertEquals(value, CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
        }

        @Test
        fun LDY_ZERO_PAGE_Test() {
            val value = Byte8(0x11)

            Memory[0x44] = value
            Memory[0xFFFC] = LDY_ZERO_PAGE
            Memory[0xFFFD] = Byte8(0x44)

            val cycles = CPU.execute(Memory)

            assertEquals(value, CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(3, cycles)
        }

        @Test
        fun LDY_ZERO_PAGE_X_Test() {
            CPU.X = Byte8(0xF)
            Memory[0xFFFC] = LDY_ZERO_PAGE_X
            Memory[0xFFFD] = Byte8(0x80)
            Memory[0x8F] = Byte8(0x33)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDX_ZERO_PAGE_Y_WrapAround_Test() {
            CPU.X = Byte8(0xFE)

            Memory[0xFFFC] = LDY_ZERO_PAGE_X
            Memory[0xFFFD] = Byte8(0x80)
            Memory[0x7E] = Byte8(0x33)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDY_ABSOLUTE_Test() {
            val address = 0b1110_1110_1010_1010

            Memory[address] = Byte8(0x11)
            Memory[0xFFFC] = LDY_ABSOLUTE
            Memory[0xFFFD] = Byte8(0b1010_1010)
            Memory[0xFFFE] = Byte8(0b1110_1110)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x11), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDY_ABSOLUTE_X_Test() {
            Memory[0x2] = Byte8(0x33)
            CPU.X = Byte8(0b0000_0001)
            Memory[0xFFFC] = LDY_ABSOLUTE_X
            Memory[0xFFFD] = Byte8(0b0000_0001)
            Memory[0xFFFE] = Byte8(0b0000_0000)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDY_ABSOLUTE_X_PageChanged_Test() {
            Memory[0x33FD] = Byte8(0x33)
            CPU.X = Byte8(0b1111_1111)
            Memory[0xFFFC] = LDY_ABSOLUTE_X
            Memory[0xFFFD] = Byte8(0b1111_1110)
            Memory[0xFFFE] = Byte8(0b0011_0010)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(5, cycles)
        }
    }

    @Nested
    @DisplayName("AND - A logical AND is performed, bit by bit, on the accumulator contents using the contents of a byte of memory.")
    inner class AND {
        @Test
        fun AND_IMMEDIATE_Test() {
            val memVal = Byte8(0b1010_1110)

            Memory[0xFFFC] = AND_IMMEDIATE
            Memory[0xFFFD] = memVal
            CPU.A = Byte8(0b1111_1100)

            val cycles = CPU.execute(Memory)

            assertEquals(2, cycles)
            assertEquals(Byte8(0b1010_1100), CPU.A)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ONE, CPU.N)
        }

        @Test
        fun LDY_ZERO_PAGE_Test() {
            val value = Byte8(0x11)

            Memory[0x44] = value
            Memory[0xFFFC] = LDY_ZERO_PAGE
            Memory[0xFFFD] = Byte8(0x44)

            val cycles = CPU.execute(Memory)

            assertEquals(value, CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(3, cycles)
        }

        @Test
        fun LDY_ZERO_PAGE_X_Test() {
            CPU.X = Byte8(0xF)
            Memory[0xFFFC] = LDY_ZERO_PAGE_X
            Memory[0xFFFD] = Byte8(0x80)
            Memory[0x8F] = Byte8(0x33)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDX_ZERO_PAGE_Y_WrapAround_Test() {
            CPU.X = Byte8(0xFE)

            Memory[0xFFFC] = LDY_ZERO_PAGE_X
            Memory[0xFFFD] = Byte8(0x80)
            Memory[0x7E] = Byte8(0x33)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDY_ABSOLUTE_Test() {
            val address = 0b1110_1110_1010_1010

            Memory[address] = Byte8(0x11)
            Memory[0xFFFC] = LDY_ABSOLUTE
            Memory[0xFFFD] = Byte8(0b1010_1010)
            Memory[0xFFFE] = Byte8(0b1110_1110)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x11), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDY_ABSOLUTE_X_Test() {
            Memory[0x2] = Byte8(0x33)
            CPU.X = Byte8(0b0000_0001)
            Memory[0xFFFC] = LDY_ABSOLUTE_X
            Memory[0xFFFD] = Byte8(0b0000_0001)
            Memory[0xFFFE] = Byte8(0b0000_0000)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(4, cycles)
        }

        @Test
        fun LDY_ABSOLUTE_X_PageChanged_Test() {
            Memory[0x33FD] = Byte8(0x33)
            CPU.X = Byte8(0b1111_1111)
            Memory[0xFFFC] = LDY_ABSOLUTE_X
            Memory[0xFFFD] = Byte8(0b1111_1110)
            Memory[0xFFFE] = Byte8(0b0011_0010)

            val cycles = CPU.execute(Memory)

            assertEquals(Byte8(0x33), CPU.Y)
            assertEquals(Byte8.ZERO, CPU.Z)
            assertEquals(Byte8.ZERO, CPU.N)
            assertEquals(5, cycles)
        }
    }
}