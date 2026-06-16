package com.sorald;

import java.util.Arrays;

public class C226370 {
    public static void main(String[] args) {
        char[] T = { 'h', 'h', 'l', 'l', 'y', 'y', 'j', 'h', 'h', 'l', 'a' };
        StringBuilder ans = new StringBuilder();
        int counter = 0;
        int j = 0;

        for (int i = 0; i < T.length; i++) {
            if (j == T.length - 1) {
                if (T[i] != T[j - 1]) {
                    counter = 1;
                }
                break;
            }

            for (j = i; j < T.length; j++) {
                if (T[i] == T[j]) {
                    counter++;
                    if (j == T.length - 1) {
                        break;
                    }
                } else {
                    ans.append(T[i]).append(counter);
                    i = j - 1;
                    counter = 0;
                    break;
                }
            }
        }

        if (counter > 0) {
            ans.append(T[T.length - 1]).append(counter);
        }

        System.out.println(ans.toString());
    }
}