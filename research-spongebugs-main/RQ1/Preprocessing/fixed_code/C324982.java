package com.sorald;
public class C324982 {
    private int a;

    public static int pow(int a, int n) {
        if ( n == 0 ) {
            return 1;
        }
        return ( a * pow(a,n-1));
    }

    public C324982() {
        System.out.println("This is constructor called.");
    }

    public static void main(String[] args) {
        int result = pow(3,5);
    }
}


Explanation:
The original code had a constructor that initializes the `a` variable with 1. However, this is not necessary in this case because we are only calling `pow` with an argument of 3 and 5. The `pow` method does not have any side effects when called directly with two arguments, so this constructor is unnecessary.