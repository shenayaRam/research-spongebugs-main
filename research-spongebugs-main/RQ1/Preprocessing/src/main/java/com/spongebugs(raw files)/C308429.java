package com.sorald;
public class C308429{
 public static void main(String[] args) {
        String s = "Radialâ„¢";
        s = s.replaceAll("[^\\x00-\\x7f]", "");
        System.out.println(s);
    }

}
