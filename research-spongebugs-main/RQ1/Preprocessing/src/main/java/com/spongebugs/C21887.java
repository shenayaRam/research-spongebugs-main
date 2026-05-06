package com.sorald;
public class C21887{
public static void main(String[] args) {
    for (int i = 1; i <= 5; i++) {
        for (int j = 1; j <= i; j++) {
            System.out.print((int) Math.pow(j, 2));
            System.out.print(" ");
        }
        System.out.println();
    }
}

}
