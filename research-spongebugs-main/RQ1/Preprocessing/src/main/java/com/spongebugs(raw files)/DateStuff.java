package com.sorald;
import java.util.Date;
import java.util.Calendar;

public class DateStuff {
    public static void main(String[] args) {
        Calendar cal = Calendar.getInstance();
        Date now = cal.getTime();

        cal.add(Calendar.SECOND, 30);
        Date later = cal.getTime();

        System.out.println("Now: " + now);
        System.out.println("Later: " + later);
    }
}

