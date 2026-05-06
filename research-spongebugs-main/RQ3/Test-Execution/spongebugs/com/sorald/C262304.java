package com.sorald;
public class C262304{

    private static final String EQUAL = "equal";
    private static final String NOT_EQUAL = "not equal";

public static void main(String[] args) throws Exception {
    String s1 = "hello";
    String s2 = "hello";

    System.out.println("our two strings: ");
    System.out.println(s1);
    System.out.println(s2);

    // one of the first thing we learned when starting with
    // java was that this is not equal
    System.out.println();
    System.out.println("compare with ==");
    if(s1.equals(s2)) System.out.println(EQUAL);
    else System.out.println(NOT_EQUAL);

    // but this is equal
    System.out.println("compare with equals()");
    if(s1.equals(s2)) System.out.println(EQUAL);
    else System.out.println(NOT_EQUAL);

    // create the byte arrays and compare them
    byte[] b1 = s1.getBytes();
    byte[] b2 = s2.getBytes();

    System.out.println();
    System.out.println("byte array 1: " + b1.toString());
    System.out.println("byte array 2: " + b2.toString());

    // same as for strings
    System.out.println("compare with ==");
    if(b1==b2) System.out.println(EQUAL);
    else System.out.println(NOT_EQUAL);

    // not equal, unlike the strings from which we
    // created the byte arrays
    System.out.println("compare with equals()");
    if(b1.equals(b2)) System.out.println(EQUAL);
    else System.out.println(NOT_EQUAL);


    // create string out of the bytes again and compare
    String ss1 = new String(b1, "UTF-8");
    String ss2 = new String(b2, "UTF-8");

    System.out.println();
    System.out.println("re-created string 1: " + ss1);
    System.out.println("re-created string 2: " + ss2);

    // this is equal again
    System.out.println("compare re-created strings with equals()");
    if(ss1.equals(ss2)) System.out.println(EQUAL);
    else System.out.println(NOT_EQUAL);
}

}
