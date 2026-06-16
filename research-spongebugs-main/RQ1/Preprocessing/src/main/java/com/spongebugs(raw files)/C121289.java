package com.sorald;
public class C121289{
public static void main(String[] args) {
    // TODO Auto-generated method stub

    String s1="abc";
    String s2="zzzABC";

    s1 = s1.toUpperCase(); //remember string immutable so have to assign once again
    s2 = s2.toUpperCase();

    if(s1.endsWith(s2) || s2.endsWith(s1))
        System.out.println("one of the string appears at the very end of others");

}

}
