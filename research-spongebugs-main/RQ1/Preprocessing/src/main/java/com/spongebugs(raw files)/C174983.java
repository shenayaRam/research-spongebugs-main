package com.sorald;
public class C174983{
public static boolean test(String a, String b) {
    String endA = a.substring(Math.max(0, a.length() - 4));
    String endB = b.substring(Math.max(0, b.length() - 4));
    return endA.equals(endB);
}

}
