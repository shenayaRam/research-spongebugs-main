package com.sorald;


import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class Snippet {

    public static void main(String[] args) throws IOException {

        Scanner s = new Scanner(System.in);

        String str[] = new String[10];
        System.out.println("Enter loop value (maximum 9)");
        int t = s.nextInt();
        for (int i = 0; i <= t; i++) {
            str[i] = s.nextLine();
        }

        System.out.println("your entered lines:");
        System.out.println(Arrays.toString(str));
    }

}

