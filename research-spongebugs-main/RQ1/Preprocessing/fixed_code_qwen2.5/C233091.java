package com.sorald;

public class C233091 {
    // <end issue>
    static long power(int b, int i) {
        if (i == 1) {
            return b;
        } else if (i % 2 == 0) {
            long p = power(b, i / 2);
            double dp = (double)p;
            num = (long)(dp * dp);
            if (num >= 1000000007)
                num %= 1000000007;
            return num;
        } else {
            long p = power(b, i / 2);
            double dp = (double)p;
            num = (long)(b * dp * dp);
            // <end issue>
            num = (long)(b * Math.pow(power(b, (i - 1)/2), 2));
            if (num >= 1000000007)
                num %= 1000000007;
            return num;
        }
    }

}