package com.sorald;

public class C204866 {
    // <end issue>

    public static String replaceToCharEntities(String str) {
        StringBuilder result = new StringBuilder(str.length());

        char surrogate = 0;
        for(char c: str.toCharArray()) {

            // if char is a high surrogate, keep it to match it
            // against the next char (low surrogate)
            if(Character.isHighSurrogate(c)) {
                surrogate = c;
                continue;
            }

            // get codePoint
            int codePoint;
            if(surrogate != 0) {
                codePoint = Character.toCodePoint(surrogate, c);
                surrogate = 0;
            } else {
                codePoint = c;
            }

            // decide wether using just a char or a character reference
            if(codePoint < 0x20 || codePoint > 0x7E || codePoint == '<'
                    || codePoint == '>' || codePoint == '&' || codePoint == '"'
                    || codePoint == '\'') {
                result.append(String.format("&#x%x;", codePoint));
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}