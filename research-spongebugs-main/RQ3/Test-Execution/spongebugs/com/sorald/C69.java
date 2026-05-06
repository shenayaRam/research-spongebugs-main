package com.sorald;
public class C69{
String weekdaygen(String s) {
        if ("Mon".equals(s)) {
            s=s.replace("mon", "MONDAY");
        }
        if ("Tue".equals(s)) {
           s= s.replace("Tue", "TUESDAY");
        }
        if ("Wed".equals(s)) {
            s=s.replace("Wed", "WEDNESDAY");
        }
        if ("Thu".equals(s)) {
            s=s.replace("Thu", "THURSDAY");
        }
        if ("Fri".equals(s)) {
            s=s.replace("Fri", "FRIDAY");
        }
        if ("Sat".equals(s)) {
            s=s.replace("Sat", "SATURDAY");
        }
        if ("Sun".equals(s)) {
            s=s.replace("Sun", "SUNDAY");
        }
        return s;

    }

}
