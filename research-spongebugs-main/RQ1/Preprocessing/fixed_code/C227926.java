package com.sorald;

public class C227926 {
    public static void main(String[] args) {
        
        int i = 0;
        String result;
// <end issue>
        long time;

        time = System.currentTimeMillis();
        while (i < Integer.MAX_VALUE) {
            result = "" + i;
// <end issue>
            i++;
        }
        System.out.println("Option 1: " + (System.currentTimeMillis() - time));

        i = 0;
        time = System.currentTimeMillis();
        while (i < Integer.MAX_VALUE) {
            result = new StringBuilder("").append(i).toString();
// <end issue>
            i++;
        }
        System.out.println("Option 1b: " + (System.currentTimeMillis() - time));

        i = 0;
        time = System.currentTimeMillis();
        while (i < Integer.MAX_VALUE) {
            result = String.valueOf(i);
// <end issue>
            i++;
        }
        System.out.println("Option 2: " + (System.currentTimeMillis() - time));

        i = 0;
        time = System.currentTimeMillis();
        while (i < Integer.MAX_VALUE) {
            result = Integer.toString(1);
// <end issue>
            i++;
        }
        System.out.println("Option 3: " + (System.currentTimeMillis() - time));
    }
}