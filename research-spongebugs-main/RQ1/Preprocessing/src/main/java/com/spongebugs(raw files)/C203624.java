package com.sorald;
public class C203624{
public static String getCollapsed(String inString) {
    char[] chars = inString.toUpperCase().toCharArray();
    StringBuilder sb = new StringBuilder(inString.length());
    char curChar = ' ';
    char lastChar = ' ';
    int lastCount = 0;
    for (int i = 0; i < chars.length; i++) {
        curChar = chars[i];
        if (i != 0) {
            if (curChar != lastChar) {
                sb.append(getRepresentation(lastChar, lastCount));
                lastCount = 0;
            }
        }
        lastChar = curChar;
        lastCount++;
    }
    sb.append(getRepresentation(lastChar, lastCount));
    return sb.toString();
}

private static String getRepresentation(char c, int count) {
    String s = "";
    if (count == 1) s = "" + c;
    else if (count == 2) s = "" + c + c;
    else s = "" + c + count;
    return s;
}

public static void main(String[] args) {
    System.out.println(getCollapsed("AAAABCCDDDD"));

}

}
