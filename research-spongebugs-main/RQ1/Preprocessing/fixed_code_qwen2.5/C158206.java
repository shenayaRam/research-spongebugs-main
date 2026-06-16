package com.sorald;

import java.util.Arrays;

public class C158206 {
    private int[] input;
    public static void display(int[] input) {
        String out = "Numbers ";
        int first = input[0];
        int last = -1;
        int older = first;
        for (int i : input) {
            if (i == older + 1) {
                last = i;
                older++;
            } else if (i > older + 1) {
                StringBuilder sb = new StringBuilder();
                while (i < input.length) {
                    sb.append(input[i]);
                    sb.append(" ");
                    i++;
                }
                out += sb.toString().substring(0, sb.length() - 1);
                out += last > first ? first + " through " + last : first;
// <end issue>
            } else if (i == input[input.length - 1]) {
                out += last > first ? first + " through " + last : first;
                out += last > first ? first + " through " + last : first;
            }
        }
        System.out.println(out);
    }

}