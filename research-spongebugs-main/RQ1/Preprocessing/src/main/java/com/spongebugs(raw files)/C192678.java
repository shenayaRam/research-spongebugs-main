package com.sorald;
import java.util.*;

class characters {

    public static void main(String[] args) {

        int upperC = 0;
        int lowerC = 0;
        char ch;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter input: ");
        String svar = input.nextLine();

        String[] ary = svar.split(" ");

        for (int i=0; i< ary.length; i++) {
            System.out.print(ary[i] + " ");
        }
    }
}

