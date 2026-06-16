package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C337374(int n) {
    // Implementation details will be provided later
}

public class C337374 {
    public static void Print(int n) {
        for (int i = n; i > 0; i--) {
            System.out.print(i);
            if (i == 1) {
                System.out.print("=");
                continue;
            }
            System.out.print("x");
        }
    }
}