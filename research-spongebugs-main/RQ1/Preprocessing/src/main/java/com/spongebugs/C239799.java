package com.sorald;
public class C239799{
public static int keywordCount(String str, String substr) {
    return str.replace(substr, substr + "x").length() - str.length();
}

}
