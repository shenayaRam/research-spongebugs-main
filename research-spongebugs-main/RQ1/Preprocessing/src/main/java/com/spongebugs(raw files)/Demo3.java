package com.sorald;

import java.util.Scanner;
public class Demo3 {
        public static void main(String[] args) {
    int a = 0;
    Scanner keyboard = new Scanner(System.in);

    do {
        System.out.println("chosewhat you want");
        System.out.println("1 - F1");
        System.out.println("2 - F2");
        System.out.println("3 - F3");
        System.out.println("4 - F4");
        System.out.println("0 - exit");

        a = keyboard.nextInt();
        if (a == 1)
            f1();
        else if (a == 2)
            f2();
        else if (a == 3)
            f3();
        else if (a == 4)
            f4();
        else if ((a >= 5) || (a < 0))
            System.out.println("Invalid Choice: Please try again");
    } while (a != 0);
    System.out.println("Done");
}

public static void f1() {
    System.out.println("F1");
}

public static void f2() {
    System.out.println("F2");
}

public static void f3() {
    System.out.println("F3");
}

public static void f4() {
    System.out.println("F4");
}

 }

