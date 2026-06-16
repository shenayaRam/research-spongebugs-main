package com.sorald;
public class C222107{
public static void main(String[] args) {
    String s = "https://www.google.com/abc.jpg is a url of an image.";
    System.out.println(s.replaceAll("https?://.*?\\s+", ""));

}

}
