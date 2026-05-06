package com.sorald;
public class C19784{
public static String formatString(String string) {
    String result = string.replaceAll("\u00F7", "/"); 
    result = result.replaceAll("\u00D7", "*"); 
    return result;
}

}
