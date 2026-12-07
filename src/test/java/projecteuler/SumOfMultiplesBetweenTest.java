package projecteuler;

import static org.junit.jupiter.api.Assertions.*;

import static projecteuler.SumOfMultiplesBetween.getSumOfMultiplesBetween;

import org.junit.jupiter.api.Test;

class SumOfMultiplesBetweenTest
{

    @Test
    void testGetSumOfMultiplesBetween()
    {
        assertEquals(23, getSumOfMultiplesBetween(0,10,3,5));
        assertEquals(233168, getSumOfMultiplesBetween(0,1000,3,5));
    }
}