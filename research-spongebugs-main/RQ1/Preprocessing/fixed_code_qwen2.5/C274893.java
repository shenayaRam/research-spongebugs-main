package com.sorald;

public class C274893 {
    private C274893() {
        // intentionally hide the implicit public constructor for demonstration purposes.
        // In real-world code, developers would typically use protected or package-private constructors.
    }

    public static void printFactors(int z) {
        for (int x = 1; x * x <= z; x++) {
            if (z % x == 0) {
                System.out.println(x);
                if (x * x != z) System.out.println(z / x);
            }
        }
    }

}