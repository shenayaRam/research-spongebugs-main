package com.sorald;

private C347194() {
    // Implementation goes here
}

public class C347194 {

    public static int difference(int num1, int num2) {
        int count = 0;
        int xor = num1 ^ num2;
        while (xor != 0) {
            count++;
            xor &= xor - 1;
        }
        return count;
    }

}