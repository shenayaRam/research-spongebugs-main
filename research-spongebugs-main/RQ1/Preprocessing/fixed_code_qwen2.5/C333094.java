package com.sorald;
public class C333094{

private C333094() {
    throw new UnsupportedOperationException("This is a private constructor.");
}

public static String getNumberString(String s) {
    for (int i = 0; s.matches(".*[AEIOUaeiou].*"); i++)
        s = s.replaceFirst("[AEIOUaeiou]", Integer.toString(i));
    return s;
}