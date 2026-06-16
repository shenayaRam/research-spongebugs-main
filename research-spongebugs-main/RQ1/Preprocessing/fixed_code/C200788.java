package com.sorald;

public class C200788 {
    private static int sample1(int i) {
        return ++i;
    }

    private static int sample2(int j) {
        return ++j;
    }

    public static void main(String[] arguments) {
        int i = 0;
        int j = 0;
        System.out.println(sample1(i++)); //0
        System.out.println(sample1(++i)); //1
        System.out.println(sample2(j++)); //1
        System.out.println(sample2(++j));//2
        System.out.println(j);//2
        System.out.println(j);//2
    }
}