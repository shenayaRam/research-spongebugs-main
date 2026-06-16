package com.sorald;

import java.util.Arrays;

public class C339865 {
    public static void main(String[] argv) {
        String str = "a:FirstElement/aa:SecondElement/aaa:ThirdElement";

        String[] splits = str.split("/[a-z]*:");

        StringBuilder finalStr = new StringBuilder();
        for (String s : splits) {
            if (!finalStr.isEmpty()) {
                finalStr.append("/");
            }
            finalStr.append(s);
        }

        System.out.println(finalStr.toString());
    }
}