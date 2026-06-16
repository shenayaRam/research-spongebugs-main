package com.sorald;
public class AnalyzingPrime
{

    public static boolean isPrime (int n)
    {
        if (n==1)
        return false;
        for (int i = 2; i < n; i++)
        {
            if (n%i==0)
            return false;
        }
        return true;

    }

    public static void main (String [] args)
    {
        int numberofPrimes = 0;
        int counter = 0;
        int number = 10000;
        //add the variable to control which prime number you want
        int primeCount = 4;
        for (int i = 2; i <= number; i++)
        {
            if (isPrime(i) == true)
            {
                counter++;
            }
        }
        System.out.println("There are "+counter+" prime numbers.");
        System.out.println("And if you care, the " + primeCount + "th prime number is "+ nthPrime(primeCount)+".");
    }

    public static int nthPrime (int n)
    {
        //if you know 1 is not prime number then why start with 0
        int i = 1;
        int nthcounter = 0;

        //should not be <= but < because when equal should not go inside the while loop
        while (nthcounter < n)
        {
            i++;
            if(isPrime(i) == true)
            {
                nthcounter++;
            }
        }

        //should not return the counter but the prime value you want
        return i;
    }
}

