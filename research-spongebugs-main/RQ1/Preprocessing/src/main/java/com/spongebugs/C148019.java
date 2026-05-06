package com.sorald;
public class C148019{
String getPattern(Integer i, String pattern) {
    //assumes a pattern that uses '#' to represent where a digit goes
    int y = 0;
    StringBuilder sb = new StringBuilder();
    String iStr = Integer.toString(i);
    for (int x = 0; x < iStr.length(); i++) {
        while (y < pattern.length()) {
            if ('#' == pattern.charAt(y)) {
                sb.append(iStr.charAt(x));
                y++;
                break;
            } else {
                sb.append(pattern.charAt(y));
                y++;                    
            }
        }
    }

    return sb.toString();
}

}
