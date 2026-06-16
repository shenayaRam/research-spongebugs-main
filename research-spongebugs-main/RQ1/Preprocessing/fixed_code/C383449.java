package com.sorald;

public class C383449 {
    public static void main(String[] args) {
        String s1 = "@01Test";
        String s2 = "@10Test";
        String s3 = "@16Test";
        String s4 = "@15Test";

        System.out.println(s1.replaceAll("@(0[0-9]|1[0-5])(?=Test)", ""));
    }

    public static void main(String[] args) {
        String s1 = "@01Test";
        String s2 = "@10Test";
        String s3 = "@16Test";
        String s4 = "@15Test";

        System.out.println(s2.replaceAll("@(0[0-9]|1[0-5])(?=Test)", ""));
    }

    public static void main(String[] args) {
        String s1 = "@01Test";
        String s2 = "@10Test";
        String s3 = "@16Test";
        String s4 = "@15Test";

        System.out.println(s3.replaceAll("@(0[0-9]|1[0-5])(?=Test)", ""));
    }

    public static void main(String[] args) {
        String s1 = "@01Test";
        String s2 = "@10Test";
        String s3 = "@16Test";
        String s4 = "@15Test";

        System.out.println(s4.replaceAll("@(0[0-9]|1[0-5])(?=Test)", ""));
    }
}