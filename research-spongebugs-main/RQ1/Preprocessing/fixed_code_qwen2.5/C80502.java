package com.sorald;
public class C80502{
    public static void main(String[] args) {
        int numBits = 8;

        int val = 0;
        int[] values = new int[]{0,1};
        values[0] = 0;
        values[1] = 1;

        for (int i = 1; i < numBits; i++) {
            int[] moreValues = new int[values.length * 2];
            int start = (int)Math.pow(2, i);
            for (int j = 0; j < values.length; j++) {
                moreValues[j * 2] = values[j] << 1;
                moreValues[j * 2 + 1] = values[j] << 1 | 1;
            }
            values = moreValues;
        }

        //print the values
        for (int value : values) {
            System.out.println(Integer.toBinaryString(value));
        }
    }
}