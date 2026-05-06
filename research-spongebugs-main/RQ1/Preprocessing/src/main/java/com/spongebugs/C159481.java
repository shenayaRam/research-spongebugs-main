package com.sorald;
public class C159481{
public static int howManyChar (String s, char c, int pos) {
    if (pos >= s.length())
        return 0;
    return s.charAt(pos) == c ? 1 : 0 + howManyChar(s, c, ++pos);
}
}
