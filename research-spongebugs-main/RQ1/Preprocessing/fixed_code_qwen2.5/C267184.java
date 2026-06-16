package com.sorald;

private C267184() {
}

public class C267184 {
    // <end issue>
    public static boolean isPrime(int n) {
        if (n == 2 || n == 3)
            return true;
        if(n <= 1 || n % 2 == 0 || n % 3 == 0)
            return false;
        int x = (int) Math.sqrt(n);
        for (int i = 1; (6 * i - 1) <= x; i++) {
            if (n % (6 * i - 1) == 0 || n % (6 * i + 1) == 0)
                return false;
        }
        return true;
    }
}