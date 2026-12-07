package projecteuler;

import static org.junit.jupiter.api.Assertions.*;

import static projecteuler.EvenFibonacciNumbers.getSumEvenValuedFibonacciTerms;

import org.junit.jupiter.api.Test;

class EvenFibonacciNumbersTest
{

    @Test
    void testGetSumEvenValuedFibonacciTerms()
    {
        assertEquals(44, getSumEvenValuedFibonacciTerms(90));
        assertEquals(4613732, getSumEvenValuedFibonacciTerms(4000000));
    }
}