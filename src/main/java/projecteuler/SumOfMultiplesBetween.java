package projecteuler;

import java.util.stream.IntStream;

public class SumOfMultiplesBetween
{

    public static void main(String[] args)
    {
        System.out.println(getSumOfMultiplesBetween(0, 10, 3, 5));
        System.out.println(getSumOfMultiplesBetween(0, 1000, 3, 5));

    }

    static int getSumOfMultiplesBetween(int start, int end, int... multiples)
    {
        return IntStream.range(start, end).filter(i -> canBeDividedByAny(i, multiples)).sum();
    }

    private static boolean canBeDividedByAny(int number, int[] multiples)
    {
        for (int integer : multiples)
        {
            if ((number % integer) == 0)
            {
                return true;
            }
        }
        return false;
    }
}
