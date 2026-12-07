package projecteuler;

import java.util.stream.IntStream;

public class EvenFibonacciNumbers
{
    public static void main(String[] args)
    {
        long number = 1000;
        System.out.println("sum evan valued fibonacci terms for " + number + " = " + getSumEvenValuedFibonacciTerms(number));
    }
    static long getSumEvenValuedFibonacciTerms(long maxNumber)
    {
        return new Fib().stream().peek(System.out::println).takeWhile(n->n<=maxNumber).filter(i->i%2==0).sum();
    }

    static class Fib
    {
        private int previous = 0;
        private int current = 1;

        private int next()
        {
            int temp = previous + current;
            previous = current;
            current = temp;
            return current;
        }

        public IntStream stream()
        {
            return IntStream.generate(this::next);
        }
    }
}
