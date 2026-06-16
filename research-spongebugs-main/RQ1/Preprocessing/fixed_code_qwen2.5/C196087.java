package com.sorald;

private C196087() {
    // Implementation details not shown
}

public class C196087 {
    // <end issue>
    public static int[] makeCumul(int[] in) {
        int[] out = new int[in.length];
        int sum = 0;
        for (int i = 0; i < in.length; i++) {
            sum += in[i];
            out[i] = sum;
        }
        return out;
    }
}