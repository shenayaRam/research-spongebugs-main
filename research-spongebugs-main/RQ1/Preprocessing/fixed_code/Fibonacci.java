package com.sorald;

public class Fibonacci {

    public static void main(String[] args) {
        new Fibonacci().calc(317811, 1);
    }

    public void calc(Integer start, Integer end) {
        Integer f = (int) ((start + Math.sqrt(5)) / 2);
        System.out.println(f);

// Strings and Boxed types should be compared using "equals()". (BUG, major)
        if (f == end) {
            return;
        }
        calc(++f, end);
    }
}