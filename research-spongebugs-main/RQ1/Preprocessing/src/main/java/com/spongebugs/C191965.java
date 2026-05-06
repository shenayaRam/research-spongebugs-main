package com.sorald;
public class C191965{
public static boolean isInteger(final String s) {
    try {
        Integer.parseInt(s);
        return true;
    } catch(NumberFormatException e) {
        return false;
    }
}

}
