package com.sorald;
public class C344160{
public static boolean isNullOrEmpty(final String pStr) {
    return pStr == null || pStr.trim().length() == 0 || pStr.trim().equalsIgnoreCase("null");
}

}
