package com.sorald;
import java.util.Arrays;

public class C255892 {
    public static void main(String[] args) {
        String s = new String("a,b,c");
        // <end issue>

        String[] split = s.split(",");
    }
}