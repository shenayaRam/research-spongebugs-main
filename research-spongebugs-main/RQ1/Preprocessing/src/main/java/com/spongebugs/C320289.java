package com.sorald;
public class C320289{
public static void main(String args[]) {
    for (int j = 1; j <= 99; j += 2) {
        System.out.print(j + " ");
        if ((j + 1) % 10 == 0) {
            System.out.println();
        }
    }
}

}
