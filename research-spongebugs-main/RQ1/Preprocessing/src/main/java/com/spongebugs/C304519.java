package com.sorald;
public class C304519{
public static void main(String[] args) {
    String s1 = "123456789";
    String s2 = "123456789111";
    String regex = "\\d(?=\\d{3})"; // each digit followed by exactly 3 digits should be replaced by X
    System.out.println(s1.replaceAll(regex, "X"));
    System.out.println(s2.replaceAll(regex, "X"));

}

}
