package com.sorald;
public class C128140{
public static String reversePrint(String s) {
    if (s.length() <= 1)
        return s;
    return reversePrint(s.substring(1)) + s.charAt(0);
}

}
