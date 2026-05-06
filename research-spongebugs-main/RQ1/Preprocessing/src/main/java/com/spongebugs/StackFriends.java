package com.sorald;
public class StackFriends {

    public static void go(short n) {
        System.out.println("short");
    }

    public static void go(Short n) {
        System.out.println("SHORT");
    }

    public static void go(Long n) {
        System.out.println("LONG");
    }

    public static void main(String[] args) {
        Short y = 6;
        Long z = 7L;
        go(y);
        go(z);
    }

}

