package com.sorald;
import java.util.Objects;

public class C369442{
public static void main(String[] args) {
    String a = "asd";
    
    Integer b = new Integer(12);
    
    // Check if the object is an instance of String
    check(b); // prints false

}

public static void check(Object o) {
    System.out.println(o instanceof String);
}