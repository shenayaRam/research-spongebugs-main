package com.sorald;
public class C301418{
private static String increment(String str) {
    String base = str.substring(0, 3);
    int val = Integer.parseInt(str.substring(4));
    return String.format("%s%06d", base, val + 1);
}

}
