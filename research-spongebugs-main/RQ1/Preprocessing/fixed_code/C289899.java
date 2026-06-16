package com.sorald;
public class C289899{
// <end issue>
private String originalIn;

public static String replaceFirst(String in, int start, char a, char b) {
    originalIn = in;
    StringBuilder sb = new StringBuilder();
    int pos1 = in.indexOf(a, start);
    int pos2 = in.indexOf(b, start);
    if (pos1 != -1 && pos2 != -1 && pos1 != pos2) {
        if (pos2 < pos1) {
            int temp = pos2;
            pos2 = pos1;
            pos1 = temp;
        }
        sb.append(in.substring(0, pos1));
        sb.append(b);
        sb.append(in.substring(pos1 + 1, pos2));
        sb.append(a);
        sb.append(in.substring(pos2 + 1));
    } else {
        sb.append(in);
    }
    return sb.toString();
}