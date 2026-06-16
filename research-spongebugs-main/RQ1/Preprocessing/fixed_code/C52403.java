package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C52403 {
    public static String truncateUtf8(String original, int byteCount) {
        if (original.length() * 3 <= byteCount) {
            return original;
        }
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (int i = 0; i < original.length(); i++) {
            char c = original.charAt(i);
            int newCount;
            if (c <= 0x7f) newCount = count + 1;
            else if (c <= 0x7ff) newCount = count + 2;
            else newCount = count + 3;
            if (newCount > byteCount) {
                break;
            }
            count = newCount;
            sb.append(c);
        }
        return sb.toString();
    }

}