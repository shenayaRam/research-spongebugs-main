package com.sorald;
public class C319305{
public String returnTime(int timeDigit) {
    String suffix = "AM";
    if (timeDigit == 0 ){
        timeDigit = 12;
    }
        return String.valueOf(timeDigit)+suffix;
    }
}
