package com.sorald;

public class C283392 {
    public static double getSalary(double rate, double hours, String status) {
        if(status.equalsIgnoreCase("o") && hours > 40) 
// <end issue>
            return 40 * rate + (1.5 * rate) * (hours-40);
        return rate * hours;
    }
}