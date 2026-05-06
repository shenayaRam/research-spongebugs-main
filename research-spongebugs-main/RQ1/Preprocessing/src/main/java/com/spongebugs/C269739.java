package com.sorald;
public class C269739{
public static void main(String[] args) {
    for (int i = 0; i <= 5; i++) {
        for (int j = 1; j <= i; j++) {
            System.out.print(((i * (i + 1)) / 2) - (i - j) + " ");
           // k++;
        }
        System.out.println(" ");
    }
}

}
