package com.sorald;
public class C269738{
public static void main(String[] args) {
    for (int i = 1; i <= 5; i++) {
        for (int j = 0; j < i; j++) {
            System.out.print((i * (i - 1)) / 2 + j + 1 + " ");
        }
    }
}

}
