package com.sorald;
public class C180625{
String lastFew(String s, int number) {
    if (number > s.length()) {
        throw new IllegalArgumentException("The string is too short!");
    } else return s.substring(s.length()-number);
 }

}
