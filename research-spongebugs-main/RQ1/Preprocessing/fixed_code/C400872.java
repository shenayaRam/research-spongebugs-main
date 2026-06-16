package com.sorald;

import java.util.Arrays;

public class C400872 {
    private static boolean[] convertToBooleanArray(byte[] bytes) {
        boolean [] result = new boolean[bytes.length * 8];

        for (int i=0; i<bytes.length; i++) {
            int index = i*8;
            result[index+0] = (bytes[i] & 0x80) != 0;
            result[index+1] = (bytes[i] & 0x40) != 0;
            result[index+2] = (bytes[i] & 0x20) != 0;
            result[index+3] = (bytes[i] & 0x10) != 0;
            result[index+4] = (bytes[i] & 0x8) != 0;
            result[index+5] = (bytes[i] & 0x4) != 0;
            result[index+6] = (bytes[i] & 0x2) != 0;
            result[index+7] = (bytes[i] & 0x1) != 0;
        }

        return result;
    }

    public static void main(String[] args) {
        // Example usage
        byte[] bytes = {0b1010, 0b0101, 0b1101, 0b0011, 0b1111, 0b1001};
        boolean[] boolArray = convertToBooleanArray(bytes);

        // Print the result
        for (int i=0; i<8; i++) {
            System.out.println("Bit " + (i+1) + ": " + boolArray[i]);
        }
    }
}