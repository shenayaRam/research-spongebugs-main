package com.sorald;
public class C259494{
public static void main(String[] args) {
    String s = "adsaa12s$21";
    s = s.substring(0, s.indexOf("$")); // upto $
    System.out.println(s);
    System.out.println(s.matches(".*?\\d.*?")); // does my string contain digits?

}

}
