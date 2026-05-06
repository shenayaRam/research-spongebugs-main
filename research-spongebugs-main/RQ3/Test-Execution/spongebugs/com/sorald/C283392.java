package com.sorald;
public class C283392{
public static double getSalary(double rate, double hours, String status) {
    if("o".equalsIgnoreCase(status) && hours > 40) 
        return 40 * rate + (1.5 * rate) * (hours-40);
    return rate * hours;
}

}
