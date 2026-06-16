package com.sorald;

public class C41536 {
    private static byte[] doublesToByteArray(double[] a) {
        int len = a.length;
        byte[] b = new byte[len];
        for (int i = 0; i < len; i++) {
            b[i] = (byte) a[i]; // Corrected the code
        }
        return b;
    }
}