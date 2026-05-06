package com.sorald;
public class Q3 {
    public static void main(String args[]) {
        int [] input=new int[]{1 ,2, 2, 5, 5, 5, 1, 7, 3, 7, 7, 7};
        int base = input[0];
        System.out.print(base);
        for (int current : input) {
            if (current != base) {
                base = current;
                System.out.print(" " + base);
            }
        }    
    }
}

