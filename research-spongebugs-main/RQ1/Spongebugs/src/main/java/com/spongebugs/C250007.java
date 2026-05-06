package com.sorald;
public class C250007{
public static void main (String[] args) {
    String s1 = "hello";
    String s2 = "hello";
    s1 = s1.intern();
    s2 = s2.intern();        
    System.out.println(s1.equals(s2)); // will print true
}

}
