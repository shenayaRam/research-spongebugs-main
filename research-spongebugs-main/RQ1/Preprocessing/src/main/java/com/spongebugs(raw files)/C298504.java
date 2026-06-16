package com.sorald;
public class C298504{
public void main(String[] args) {
    for(int year = 2001 ; year <= 2100 ; ++year) {
        if(isLeapYear(year)) {
            System.out.println(year);
        }
    }
}

public static boolean isLeapYear(int year) {
    if (year % 4 != 0) {
        return false;
    } else if (year % 400 == 0) {
        return true;
    } else if (year % 100 == 0) {
        return false;
    } else {
        return true;
    }
}

}
