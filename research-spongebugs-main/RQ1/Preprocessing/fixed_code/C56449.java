package com.sorald;
public class C56449 {

        throw new UnsupportedOperationException("C56449 is a static inner class and cannot be instantiated.");
    }

    public static boolean isPrime(int n) {
       if( n % 2 == 0 ) {
           return false;
       }
       double root = Math.sqrt(n);
       for ( int i = 3; i < root; i+=2 ) {
           if( n % i == 0 ) { 
               return false;
           }
       }
       return true;
    }
}