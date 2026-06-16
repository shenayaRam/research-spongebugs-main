package com.sorald;

public class C181960 {
    private static void printNum(int number) {
        String s = number + "";
        StringBuilder sb = new StringBuilder(s);
        s = sb.reverse().toString();
        sb = new StringBuilder();
        for (int i = 0; i < s.length() - 1; i++) {
            if ((i & 1) != 0 && i != 1)
                sb.append(',');
            sb.append(s.charAt(i));
        }
        System.out.println(sb);
    }
}