package com.sorald;
public class C246852{
public static void main(String[] args) {
    String s1 = "my name is xyz";
    String s2 = " ";
   // screw everything else. Does my string start with a letter, a digit,._ etc?
    System.out.println(s1.matches("^[\\w\\d.,-_].*"));
    System.out.println(s2.matches("^[\\w\\d.,-_].*"));

}

}
