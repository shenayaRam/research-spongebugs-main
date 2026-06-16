package com.sorald;
public class C213320{
public static void main(String args[]) {
    Integer a = -1;
    passIntegerToInt(a); // <-- Auto Un-Boxing
}

private static void passIntegerToInt(int a) {
    System.out.println(a);
}

}
