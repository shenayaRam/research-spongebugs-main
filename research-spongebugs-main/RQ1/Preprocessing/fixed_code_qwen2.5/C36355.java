package com.sorald;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class C36355 {
    public double getDouble(String str) {

        if (str != null) {
            Matcher matcher = Pattern.compile("[^a-zA-Z0-9]").matcher(str);
            if (matcher.find()) {
                return 0;
            }
            return Double.parseDouble(str);
        } else {
            return 0;
        }
    }

}