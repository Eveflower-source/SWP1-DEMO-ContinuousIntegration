package demo;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculatorTest {

    @Test
    public void testAdd() {
        Calculator calculator = new Calculator();
         assertEquals("2 + 3 should equal 5", 5, calculator.add(2, 3));
         assertEquals("-2 + 2 should equal 0", 0, calculator.add(-2, 2));
    }

    @Test
    public void testSubtract() {
        Calculator calculator = new Calculator();
        // Intentionally causing this test to fail
        assertEquals("3 - 2 should equal 1", 1, calculator.subtract(3, 2)); // This should be 1, but we expected 2
        assertEquals("2 - 3 should equal -1", -1, calculator.subtract(2, 3));
    }
}
