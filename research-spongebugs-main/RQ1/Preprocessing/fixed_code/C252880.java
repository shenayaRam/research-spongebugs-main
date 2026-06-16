package com.sorald;

public class C252880 {
    public static char[] value = new char[]{' ', ' ', 't', 'w', 's', ' ', ' ', ' '};

    public static void main(String[] args) {
        normal();
        optimized();
    }

    public static void normal() {
        long start = System.nanoTime();
        String s = new String(value).trim();

        System.out.println("normal   : '" + s + "' " + (System.nanoTime() - start) + "ns");
    }

    public static void optimized() {
        long start = System.nanoTime();

        int len = value.length;
        int st = 0;
        char[] val = value;    /* avoid getfield opcode */

        while ((st < len) && (val[st] <= ' ')) {
            st++;
        }
        while ((st < len) && (val[len - 1] <= ' ')) {
            len--;
        }
        String s = new String(value, st, len - st);

        System.out.println("optimized: '" + s + "' " + (System.nanoTime() - start) + "ns");
    }
}