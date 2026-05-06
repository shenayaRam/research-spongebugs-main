package com.sorald;
public class C116222{
    public static void main(String[] args) {

        double x = 4.0;
        long y = 10;
        byte z = 8;
        char c = 'd';

        System.out.println (y*++z); // this is 10 * 9 = 90
        System.out.println ((z-- -6.0)); // this is 9 - 6 = 3
        System.out.println ('d'*0.5); // this is 100 * 0.5 = 50.0

        // System.out.println (y*++z / (z-- -6.0) + 'd'*0.5);

    }

}
