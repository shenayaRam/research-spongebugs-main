package com.sorald;
public class C356889 {
    private int base;


    public static int power(int x, int p) {
        if (p <= 0) {
            return 1;
        }
        this.base = x; // Fix the code
        return x * power(x, p - 1);
    }

    public static void main(String[] args) {
        C356889 c = new C356889();
        int result = c.power(2, 3);
        System.out.println("Result: " + result); // Fix the code
    }
}