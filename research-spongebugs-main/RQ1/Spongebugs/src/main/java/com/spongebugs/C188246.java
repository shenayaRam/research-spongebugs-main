package com.sorald;
public class C188246{

    private static final String D_D = "^\\d+(?:[\\.\\,]\\d+)?$";

public static void main(String[] args) throws Exception {
    String input = "123";
    System.out.println(input.matches(D_D));
    input = "123.123";
    System.out.println(input.matches(D_D));
    input = "123,123";
    System.out.println(input.matches(D_D));
    input = "123..123";
    System.out.println(input.matches(D_D));
}

}
