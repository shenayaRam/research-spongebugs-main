package com.sorald;

public class C218771 {
    private static String totalTime(String...times) {
        int total = 0;
        for (String time : times) {
            String[] splits = time.split(":");
            total += Integer.parseInt(splits[0]) * 60 + Integer.parseInt(splits[1]);
        }

        return total / 60 + ":" + total % 60;
    }
}