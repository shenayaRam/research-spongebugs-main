package com.sorald;

private C89459() {
    // Constructor implementation goes here.
}

public class C89459 {
    public static int factor(int num) {
        if (num % 2 == 0) return 2;
        for (int tst = 3; tst * tst <= num; tst += 2) {
            if (num % tst == 0)
                return tst;
        }
        // Add more code here to handle the case when num is prime
        return num;
    }

}