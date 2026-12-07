package projecteuler;

import static projecteuler.Utils.isPrime;

public class LargestPrimeFactor
{
    public static void main(String[] args)
    {
        int number = 100;
        long largestPrimeFactor = getLargestPrimeFactor(number);
        System.out.println("largest prime factor for " + number + " = " + largestPrimeFactor);

    }

    static long getLargestPrimeFactor(long number)
    {
        long i=2;
        while (true)
        {
            if (isPrime(i))
            {
                if (number % i == 0)
                {
                    long factor = number / i;
                    if (isPrime(factor))
                    {
                        return factor;
                    }
                }
            }
            i++;
        }
    }
}
