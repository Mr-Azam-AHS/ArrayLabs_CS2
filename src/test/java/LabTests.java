import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.DisplayName;

public class LabTests {

    @Nested
    @DisplayName("ArrayFunHouse Tests")
    class ArrayFunHouseTests {

        @Test
        public void testGetSum() {
            int[] arr = { 1, 2, 3, 4, 5 };
            // Sum of indices 1 to 4 (2+3+4+5) = 14?
            // Or if range is inclusive start, exclusive end?
            // Based on your expected "9", you likely summed indices 1, 2, 3 (2+3+4 = 9)
            assertEquals(9, ArrayFunHouse.getSum(arr, 1, 4),
                    "getSum() failed to return correct sum for range [1, 4)");
        }

        @Test
        public void testGetCount() {
            int[] arr = { 1, 2, 2, 3, 2 };
            assertEquals(3, ArrayFunHouse.getCount(arr, 2),
                    "getCount() failed to count occurrences correctly");
        }

        @Test
        public void testRemoveVal() {
            int[] arr = { 1, 2, 3, 2, 4 };
            int[] expected = { 1, 3, 4 };
            assertArrayEquals(expected, ArrayFunHouse.removeVal(arr, 2),
                    "removeVal() did not remove the target value correctly");
        }
    }

    @Nested
    @DisplayName("ArrayFunHouseTwo Tests")
    class ArrayFunHouseTwoTests {

        @Test
        public void testGoingUp() {
            int[] up = { 1, 2, 6, 9, 23 };
            int[] notUp = { 9, 11, 13, 8 };
            assertAll("goingUp verification",
                    () -> assertTrue(ArrayFunHouseTwo.goingUp(up), "goingUp() returned false for an ascending array"),
                    () -> assertFalse(ArrayFunHouseTwo.goingUp(notUp), "goingUp() returned true for a mixed array"));
        }

        @Test
        public void testGoingDown() {
            int[] down = { 31, 12, 6, 2, 1 };
            int[] notDown = { 31, 20, 10, 15, 9 };
            assertAll("goingDown verification",
                    () -> assertTrue(ArrayFunHouseTwo.goingDown(down),
                            "goingDown() returned false for a descending array"),
                    () -> assertFalse(ArrayFunHouseTwo.goingDown(notDown),
                            "goingDown() returned true for a mixed array"));
        }

        @Test
        public void testGetCountValuesBiggerThanX() {
            int[] sample = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 6 };
            // Interpretation: Get '3' values that are bigger than '5'
            int[] expected = { 6, 7, 8 };
            assertArrayEquals(expected, ArrayFunHouseTwo.getCountValuesBiggerThanX(sample, 3, 5),
                    "getCountValuesBiggerThanX() failed to retrieve the correct subset");
        }
    }

    @Nested
    @DisplayName("Odds and Evens Tests")
    class OddsAndEvensTests {
        @Test
        public void testGetAllEvens() {
            int[] sample = { 1, 2, 3, 4, 5, 6 };
            int[] expected = { 2, 4, 6 };
            assertArrayEquals(expected, OddsAndEvens.getAllEvens(sample),
                    "getAllEvens() failed to return all even numbers");
        }

        @Test
        public void testGetAllOdds() {
            int[] sample = { 1, 2, 3, 4, 5, 6 };
            int[] expected = { 1, 3, 5 };
            assertArrayEquals(expected, OddsAndEvens.getAllOdds(sample),
                    "getAllOdds() failed to return all odd numbers");
        }
    }

    @Nested
    @DisplayName("Object Lab Tests")
    class ObjectLabTests {

        @Test
        public void testRomanNumeral() {
            RomanNumeral r1 = new RomanNumeral(9);
            assertEquals(9, r1.getNumber(), "RomanNumeral(int) constructor or getNumber() failed");

            RomanNumeral r2 = new RomanNumeral("IX");
            // Assuming getNumber() should work for both constructors
            assertEquals(9, r2.getNumber(), "RomanNumeral(String) constructor failed to parse 'IX'");
            // Verify toString()
            assertEquals("IX", r2.toString(), "RomanNumeral.toString() failed");
        }

        @Test
        public void testArrayStats() {
            ArrayStats as = new ArrayStats();
            // Note: If ArrayStats requires data to be loaded, this test is weak.
            // Assuming it processes an internal array or defaults to empty.
            int result = as.getNumGroupsOfSize(2);
            assertTrue(result >= 0, "getNumGroupsOfSize() returned a negative number");
        }

        @Test
        public void testFibonacci() {
            Fibonacci f = new Fibonacci();
            // Just checking NotNull is a "smoke test".
            // Try to check a real value if possible, e.g.:
            // assertEquals(1, f.getFib(2));
            assertNotNull(f.toString(), "Fibonacci.toString() returned null");
        }

        @Test
        public void testHistogram() {
            Histogram h = new Histogram();
            // Try to check real behavior if possible
            assertNotNull(h.toString(), "Histogram.toString() returned null");
        }

        @Test
        public void testTree() {
            Tree t = new Tree();
            assertNotNull(t.toString(), "Tree.toString() returned null");
        }
    }
}