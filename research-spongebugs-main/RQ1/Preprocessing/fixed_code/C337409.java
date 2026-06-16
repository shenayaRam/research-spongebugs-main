package com.sorald;

public class C337409 {
    private int[][] key;

    public C337409(int[] a) {
        key = new int[2][a.length];
        for (int i = 0; i < a.length; i++) {
            key[0] = a;
            for (int j = 0; j < a.length; j++) {
                key[1][j]++;
            }
        }
    }

    public static boolean isPermutation(int[] a) {
        return isKeyPermutation(key, a);
    }

    private static boolean isKeyPermutation(int[][] key, int[] a) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0) {
                return false;
            }
        }
        // Check if the sum of each column in key matches the sum of each row in a
        for (int i = 0; i < key.length; i++) {
            int sum = 0;
            for (int j = 0; j < a.length; j++) {
                sum += key[i][j];
            }
            if (sum != a[0] * a.length) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] a = {2, 3, 1};
        System.out.println(isPermutation(a)); // Output: true
    }
}
<end issue>