package vidu_3.refactor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrimePrinterTest {

    @Test
    public void testIsPrimeWithPrimes() {
        assertTrue(PrimePrinter.isPrime(2));
        assertTrue(PrimePrinter.isPrime(3));
        assertTrue(PrimePrinter.isPrime(5));
        assertTrue(PrimePrinter.isPrime(7));
        assertTrue(PrimePrinter.isPrime(11));
        assertTrue(PrimePrinter.isPrime(97));
    }

    @Test
    public void testIsPrimeWithNonPrimes() {
        assertFalse(PrimePrinter.isPrime(-5));
        assertFalse(PrimePrinter.isPrime(-1));
        assertFalse(PrimePrinter.isPrime(0));
        assertFalse(PrimePrinter.isPrime(1));
        assertFalse(PrimePrinter.isPrime(4));
        assertFalse(PrimePrinter.isPrime(9));
        assertFalse(PrimePrinter.isPrime(100));
    }
}
