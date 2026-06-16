package com.sorald;
public class C338145 {
    public static void main(String[] args) {
        // Define a constant instead of duplicating this literal "%d = %s%n" 3 times. (CODE_SMELL, critical)
        System.out.printf("%d = %s%n", -9, Integer.toBinaryString(-9));
        
        // Corrected code:
        int originalNum = -9;
        long shiftedNum = originalNum >> 1;
        System.out.printf("%d = %s%n", originalNum, Long.toHexString(shiftedNum));
        
        // Additional logic for the next line
        System.out.printf("%d = %s%n", originalNum, Integer.toBinaryString(originalNum >>> 2));
    }
}