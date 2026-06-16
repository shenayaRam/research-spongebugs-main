package com.sorald;
public class C178896{
    public static void main(String[] args) {
        Integer a = new Integer(5);
        // This is effectively what you did with your = 5;, the primitive gets promoted

        Integer b = null;

        System.out.println(a); // Outputs: 5
        System.out.println(b); // Output: null
    }
}