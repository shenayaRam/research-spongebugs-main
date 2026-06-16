package com.sorald;

private C43560() {
    // Hide the implicit public constructor.
}

public class C43560 {
    public static int radixToShift(int radix) {
        int shift = 0;
        for (int i = 0; radix >> i > 1; i++) {
            shift++;
        }
        return shift;
    }

}