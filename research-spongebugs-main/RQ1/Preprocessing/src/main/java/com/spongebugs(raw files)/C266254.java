package com.sorald;
public class C266254{
public String toggleAscii(String s) {
    StringBuilder sb = new StringBuilder(s.length());

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z') {
            boolean isLower = (c & 0x20) == 0x20; // binary 100000 (sixth bit, 2^5)
            c = (char) (isLower ? (c & 0xdf) : (c | 0x20));
        }
        sb.append(c);
    }

    return sb.toString();
}

}
