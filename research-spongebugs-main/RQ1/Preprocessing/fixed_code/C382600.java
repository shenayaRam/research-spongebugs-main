package com.sorald;
public class C382600 {
    private C382600() {
        // intentionally hides the implicit public one
    }

    public static void countEvens(int[] x) {
        int count = 0;
        for (int number : x)
            if (number % 2 == 0)
                count++;
        System.out.println(count);
    }
}