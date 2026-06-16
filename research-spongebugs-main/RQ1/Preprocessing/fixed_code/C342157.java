public class C342157{

public static boolean isPrime(int number){
    if (number == 0 || number == 1) 
        return false;
    else
    {
        for (int divisor = 2; divisor <= number ; divisor++) 
        {
               if (number % divisor ==0)
                    primeFlag = 1;
            }
            // If we didn't find any divisors, it's prime.
            return primeFlag == 0;
        }
    }

}