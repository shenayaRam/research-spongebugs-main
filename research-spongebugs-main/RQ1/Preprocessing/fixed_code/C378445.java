package com.sorald;
public class C378445{
    Integer i = 5;         // Autoboxing

    int val = 15; // Unboxing

    public static void main(String[] args) {
        C378445 obj = new C378445();
        System.out.println(obj.i);   // Output: 5
        System.out.println(obj.val);  // Output: 15
    }
}
public class C378445{
    Integer i = 5;         // Autoboxing

    int val = new Integer(15); // Unboxing
    private void someMethod() {
        // This line is causing an error because val is not properly cast to Integer.
        int num = 20;
    }
}