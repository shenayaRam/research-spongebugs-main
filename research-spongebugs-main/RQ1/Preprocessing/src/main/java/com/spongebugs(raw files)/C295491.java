package com.sorald;
public class C295491{
public static int countChar(final String str, final char c) {
    return str.replaceAll("[^" + c + "]","").length();
}

}
