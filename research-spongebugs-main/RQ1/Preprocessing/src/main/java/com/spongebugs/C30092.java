package com.sorald;
public class C30092{
public static void main(String[] args) {
    String test = "\\\\r New Value";
    System.out.println(test);
    test = test.replaceAll("\\\\r",  "\\r");
    System.out.println("output: " + test);
}

}
