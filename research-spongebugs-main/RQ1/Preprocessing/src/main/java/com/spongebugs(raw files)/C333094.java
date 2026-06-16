package com.sorald;
public class C333094{
public static String getNumberString(String s) {
    for (int i = 0; s.matches(".*[AEIOUaeiou].*"); i++)
        s = s.replaceFirst("[AEIOUaeiou]", Integer.toString(i));
    return s;
}

}
