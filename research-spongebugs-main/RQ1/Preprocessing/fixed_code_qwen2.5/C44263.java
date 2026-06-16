package com.sorald;

public class C44263 {

    private static Integer prev = null;

    public static int countOneDigit(int num) {
        String s = String.valueOf(num);
        if (s.indexOf('1') < 0) {
            return 0;
        }
        int count = 0;
        for (char c : s.toCharArray()) {
            switch (c) {
                case '1':
                    count++;
                    break;
            }
        }
        return count;
    }

    public static int countOne(int n) {
        int count = 0;
        if (prev != null) {
            prev += countOneDigit(n);
            return prev;
        }
        for (int i = 1; i <= n; i++) {
            count += countOneDigit(i);
        }
        prev = count;
        return count;
    }

}