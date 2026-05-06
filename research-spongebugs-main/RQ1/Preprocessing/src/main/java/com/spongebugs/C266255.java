package com.sorald;
public class C266255{
public String toggle(String s) {
    StringBuilder sb = new StringBuilder(s.length());

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        boolean isUpper = Character.isUpperCase(c);
        sb.append(isUpper ? Character.toLowerCase(c) : Character.toUpperCase(c));
    }

    return sb.toString();
}

}
