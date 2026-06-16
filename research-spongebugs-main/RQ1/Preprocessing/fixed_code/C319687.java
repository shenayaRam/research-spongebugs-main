package com.sorald;

public class C319687 {
    private C319687() { // add a private constructor to hide the implicit public one

    }

    public static int[] toIntArray(final char[] source) {
        if (source == null || source.length == 0) { // check for null or empty array
            return new int[0];
        }

        final String sourceAsStr = String.copyValueOf(source); // convert array to string
        final String[] numbers = sourceAsStr.split(" "); // split string on "space"; each part contains a number
        final int[] result = new int[numbers.length];

        for(int i = 0; i < numbers.length; i++) {
            try {
                result[i] = Integer.parseInt(numbers[i]);
            } catch (final NumberFormatException e) {
                // handle exception
                return new int[0]; // return empty array on exception
            }
        }
        return result;
    }

}