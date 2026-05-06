package com.sorald;


public class ConvertToLong {

    public static void main(String[] args) {
        String s = "3.6";
        double d = Double.parseDouble(s);
        long truncated = (long) d;
        long rounded = Math.round(d);

        System.out.println(" original: " + s);
        System.out.println("truncated: " + truncated);
        System.out.println("  rounded: " + rounded);
    }
}

