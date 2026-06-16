package com.sorald;

public class C171073 {
    public void test() {
        int x = 0;
       try { 
           return;
       } catch(Exception ex) { 
           ex.printStackTrace();
       }
       
        System.out.println("Hello from finally");
        
        System.out.println("Hello from after catch");
    }

    public static void main(String[] args) {
        C171073 instance = new C171073();
        instance.test();
    }
}