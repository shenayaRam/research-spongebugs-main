package com.sorald;

import java.util.Scanner;

public class C21889 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        for (int i = 1; i <= 4; i++) {
            int j2;
            for (int j = 1; j <= i; j++) {
                System.out.print(j2 = (int) Math.pow(j, i));
                // <end issue>
            }
        }
        scanner.close();
    }
}