package com.sorald;
public class C192247{
public static void main(String[] args) {
    String s = "India123156 hel12lo 10000 cricket 21355 sport news 000Fifa";
    // String s = "cricket abc";
    // cricket sport news
    System.out.println(s.replaceAll("\\b\\w+?[0-9]+\\w+?\\b", "").trim());

}

}
