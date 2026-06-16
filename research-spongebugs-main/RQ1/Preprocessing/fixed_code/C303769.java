package com.sorald;

import java.util.Scanner;

public class MyAccount {
    String name;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your name:");
        name = scanner.nextLine();
        // Here you can add logic to use the name
    }
}