package com.sorald;
public class C376981 {
    public static void main(String[] args) {
        Object myObject = true ? new Integer(25) : new Double(22.0);
        System.out.println(myObject); // Corrected to print 25
    }
}