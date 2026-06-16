package com.sorald;
public class C213317{
public static void main(String args[]) {
    int a = -1;
    passIntToInteger(a); // <-- Auto Boxing
}

private static void passIntToInteger(Integer a) {
    System.out.println(a);
}

}
