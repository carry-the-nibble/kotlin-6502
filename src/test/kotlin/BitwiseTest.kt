import types.Byte8
import types.Word16
import kotlin.test.Test
import kotlin.test.assertEquals

class BitwiseTest {

    @Test
    fun byte8Test() {
        val a = Byte8(0b1011_0000)
        val b = Byte8(0b1111_1110)

        val byte8AfterAnd = a and b
        val byte8AfterOr = a or b
        val byte8AfterXor = a xor b
        val byte8AfterNot = !b;
        val byte8AfterLeft = a shl 2;
        val byte8AfterRight = b shr 3;

        assertEquals(0b1011_0000, byte8AfterAnd.getInt())
        assertEquals(0b1111_1110, byte8AfterOr.getInt())
        assertEquals(0b0100_1110, byte8AfterXor.getInt())
        assertEquals(0b0000_0001, byte8AfterNot.getInt())
        assertEquals(0b1100_0000, byte8AfterLeft.getInt())
        assertEquals(0b0001_1111, byte8AfterRight.getInt())

    }

    @Test
    fun word16Test() {
        val a = Word16(0b1011_0000_1111_0101)
        val b = Word16(0b1111_0100_1010_1111)

        val word16AfterAnd = a and b
        val word16AfterOr = a or b
        val word16AfterXor = a xor b
        val word16AfterNot = !b;
        val word16AfterLeft = a shl 4;
        val word16AfterRight = b shr 3;

        assertEquals(0b1011_0000_1010_0101, word16AfterAnd.getInt())
        assertEquals(0b1111_0100_1111_1111, word16AfterOr.getInt())
        assertEquals(0b0100_0100_0101_1010, word16AfterXor.getInt())
        assertEquals(0b0000_1011_0101_0000, word16AfterNot.getInt())
        assertEquals(0b0000_1111_0101_0000, word16AfterLeft.getInt())
        assertEquals(0b0001_1110_1001_0101, word16AfterRight.getInt())
    }

    @Test
    fun littleEndianTest() {
        val a = Word16(0b1011_0000_1111_0101)
        assertEquals(0b1111_0101_1011_0000, a.toLittleEndian().getInt())
    }

    @Test
    fun toWord16Test() {
        val low = Byte8(0b1010_1010)
        val high = Byte8(0b1110_1110)

        // changes bytes order (first high then low)
        val result = Word16(low, high)

        assertEquals(0b1110_1110_1010_1010, result.getInt())
    }
}