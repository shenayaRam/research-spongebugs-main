package com.sorald;
public class C43739 {
    public static void main(String[] args) {
        String s0 = "Stackoverflow";
        String s1 = s0; // Fix: Remove the constructor call
        System.out.println(s1); // Print the value of s1
    }
}