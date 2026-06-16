package com.sorald;
public class C269466{
public static void main(String[] args) {
    String s1 = new String("Raja");
    
    // <end issue>
    String s2 = new String("Raja");
    
    System.out.println("s1==s2::" + (s1.equals(s2)));
}