package com.sorald;
public class C308732{
public static void main(String[] args) {
        String s1= "Foo1Bar";
        String s2 = "Foo11bar";
        String s3 = "foo1bar2";
        String regex = "(?<=[a-zA-Z])\\d(?=[a-zA-Z])";// positive look-behind and positive look-ahead for characters a-z A-Z surrounding digit
        System.out.println(s1.replaceAll(regex, " "));
        System.out.println(s2.replaceAll(regex, " "));
        System.out.println(s3.replaceAll(regex, " "));
    }

}
