package com.sorald;
public class C187393{
public static void main(String[] args) {
    int maxRows = 14;
    int spaces = String.valueOf(maxRows).length();

    for (int i = 1; i <= maxRows; i++) {            // for each row
        for (int j = 1; j <= maxRows - i; j++) {    // add spaces to the left
            for (int l = 1; l <= spaces; l++) {     // according to number of digits
                System.out.print(" ");
            }
        }
        for (int k = 1; k <= i; k++) {              // for each column
            System.out.print(i);
            for (int l = String.valueOf(i).length(); l <= spaces * 2 - 1; l++) {    // add spaces inbetween
                System.out.print(" ");
            }
        }
        System.out.print(System.getProperty("line.separator"));
    }
}

}
