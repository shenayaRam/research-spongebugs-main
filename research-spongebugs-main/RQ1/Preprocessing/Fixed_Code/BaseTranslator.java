package com.sorald;

public class BaseTranslator {

    private BaseTranslator() {
    }

    public static int[] convertBase(int[] f, int a, int b, int p) {
        if (a < 2) {
            return null;
        }
        if (b < 2) {
            return null;
        }
        if (p < 1) {
            return null;
        }
        if (f == null) {
            return null;
        }

        int[] converted = new int[p];
        int n = f.length;

        for (int i = 0; i < n; i++) {
            if (f[i] < 0 || f[i] >= a) {
                return null;
            }
        }

        int[] copy = new int[n];

        for (int i = 0; i < n; i++) {
            copy[i] = f[i];
        }

        for (int i = 0; i < p; i++) {
            int carry = 0;

            for (int idx = n - 1; idx >= 0; idx--) {
                int x = copy[idx] * b + carry;
                int next = x % a;
                carry = x / a;

                copy[idx] = next;
            }

            converted[i] = carry;
        }

        return converted;
    }
}