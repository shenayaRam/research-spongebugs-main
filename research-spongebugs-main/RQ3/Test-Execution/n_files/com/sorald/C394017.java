package com.sorald;
public class C394017{
public static int computeStr(String str) {
        if (str.equals("")) {
            return 0;
        }

        int x = 1;
        for (int i = 0; i < str.length() - 1; i++) {
            x = x * 10;
        }
        x = x * Integer.parseInt(str.substring(0, 1));
        return x + computeStr(str.substring(1));
    }

}
