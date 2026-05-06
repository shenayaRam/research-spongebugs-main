package com.sorald;
public class C374076{
private static void enumBitPatterns(String pattern) {
    int len = pattern.length();

    int xCount = 0;
    for (int iChar = 0; iChar < len; ++iChar) {
        if (pattern.charAt(iChar) == 'x') {                
            ++xCount;
        }
    }

    StringBuilder builder = new StringBuilder(len);

    long enumCount = 1L << xCount;
    for (long iEnum = 0; iEnum < enumCount; ++iEnum) {
        builder.delete(0, len);
        long val = iEnum;

        for (int iChar = 0; iChar < len; ++iChar) {
            char ch = pattern.charAt(iChar);                
            if (ch == 'x') {
                builder.append((char)('0' + (val & 1)));
                val >>= 1;
            } else {
                builder.append(ch);
            }
        }

        System.out.println(builder);
    }
}

}
