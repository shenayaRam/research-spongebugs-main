package com.sorald;
public class C303365{
public static void main(String[] args) {
    for (int row=0; row<7; row++) {
        for (int col=0; col<7; col++) {
            System.out.print((col == 0) || (row == 6) || (col > row) ? "*" : " ");
        }
        System.out.println();
    }
}

}
