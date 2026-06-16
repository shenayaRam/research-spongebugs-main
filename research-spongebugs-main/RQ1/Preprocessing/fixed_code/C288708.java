package com.sorald;
public class C288708 {
    public String PerfectRound(String number, int limit) {
        // System.out.println(number);
        StringBuilder t = new StringBuilder();
        int c = 0, e = number.length();
        do {
            try {
                if (String.valueOf(number.charAt(c)).equals(".")) {
                    if (limit == 0) {
                        break;
                    }
                    e = c + limit + 1;
                } else {
                    t.append(number.charAt(c));
                }
            } catch (Exception je) {
                t.append("0");
            }
            c++;
        } while (c < e);
        return t.toString();
    }
}