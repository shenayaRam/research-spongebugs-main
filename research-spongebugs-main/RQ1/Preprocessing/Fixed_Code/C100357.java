package com.sorald;

public class C100357 {
    private C100357() {
    }

    public static int summary(String s) {
        String[] tokens = s.split("\\s+");
        int sum = 0;
        for (String token : tokens) {
            try {
                int val = Integer.parseInt(token);
                sum += val;
            } catch (NumberFormatException ne) {
                // Do nothing
            }
        }
        return sum;
    }
}