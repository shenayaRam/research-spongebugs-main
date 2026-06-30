package com.sorald;

public class AccessingMembers {
    static Object[] obj = null;

    public static void main(String[] args) {
        obj = new Object[2];
        obj[1] = Integer.valueOf(10);
        printObject(1);
    }

    public static void printObject(int i) {
        if (i == 0) {
            System.out.println(obj[0].toString());
        }
        if (i == 1) {
            System.out.println(obj[1].toString());
        }
    }
}