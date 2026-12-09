import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberProgramTest {

    @Test
    void largestInMixedArray() {
        assertEquals(9, NumberProgram.findResult(new int[]{3, 9, 2, 7}));
    }

    @Test
    void largestAtEnd() {
        assertEquals(12, NumberProgram.findResult(new int[]{1, 5, 12}));
    }

    @Test
    void allNegativeNumbers() {
        assertEquals(-2, NumberProgram.findResult(new int[]{-8, -2, -5}));
    }

    @Test
    void singleElement() {
        assertEquals(4, NumberProgram.findResult(new int[]{4}));
    }

    @Test
    void duplicateLargest() {
        assertEquals(6, NumberProgram.findResult(new int[]{6, 1, 6, 3}));
    }

    @Test
    void emptyArrayReturnsMinValue() {
        assertEquals(Integer.MIN_VALUE, NumberProgram.findResult(new int[]{}));
    }
}
