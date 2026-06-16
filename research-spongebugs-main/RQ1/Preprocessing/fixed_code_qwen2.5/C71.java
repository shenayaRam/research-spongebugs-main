package com.sorald;
public class C71{
 String weekdaygen(String s) {
        // Move the "Mon" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if (!s.equals("Mon")) {
            s = s.replace("mon", "MONDAY");
        }
        //same for rest of them

        return s;

    }

}