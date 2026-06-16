package com.sorald;
class Primes {
    static int[] primeSieve(int max) {
        boolean[] sieve = new boolean[max];
        for(int i = 2; i < sieve.length; i++) {
            sieve[i] = true;
        }
        int prime = 2;
        while(prime*prime < max) {
            for(int i = prime*2; i < max; i += prime) {
                sieve[i] = false;
            }
            prime++;
            while(!sieve[prime]) prime++;
        }
        int primesSize = 0;
        for(int i = 0; i < max; i++) {
            if(sieve[i]) primesSize++;
        }
        int[] primes = new int[primesSize];
        for(int i = 0, j = 0; i < max; i++) {
            if(sieve[i]) primes[j++] = i;
        }
        return primes;
    }

    static boolean isSummable(int num, int[] primes) {
        for(int i = 0; i < primes.length && primes[i] < num; i++) {
            int j = num-primes[i];
            int index = java.util.Arrays.binarySearch(primes, j);
            if(index >= 0) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] primes = primeSieve(1000000);
        System.out.println(primes.length);

        System.out.println(isSummable(575210, primes));
    }
}

