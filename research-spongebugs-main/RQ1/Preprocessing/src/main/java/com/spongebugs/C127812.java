package com.sorald;
public class C127812{
public static void main(String[] args) {
        Integer[] a = new Integer[4];
        a[0] = 10;
        a[1] = 20;
        a[2] = 30;
        a[3] = 40;
        myMethod(a);
    }

    public static void myMethod(Integer... args) {
        for (Integer i : args) {
            System.out.println(i);
        }
    }

}
