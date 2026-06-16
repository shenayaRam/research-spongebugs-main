package com.sorald;
public class C179224 {
    private String firstFour;

    // <end issue>

    public static boolean compareLast4(String one, String two) {

        if (one.length() != two.length() || one.length() < 4) return false;

        firstFour = one.substring(one.length() - 4);
        secondFour = two.substring(two.length() - 4);

        return firstFour.equals(secondFour);
    }
}