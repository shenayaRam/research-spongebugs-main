package com.sorald;

public class C383666 {
private String secret;


public static String check(String s) {
    if (s.equals("DDD-DD-DDDD")) {  // First check that your sting is DDD-DD-DDDD
        return "SSN".replace("D", "SSN");
    } else { 
        s = "invalid SSN";
        return s;
    }
}