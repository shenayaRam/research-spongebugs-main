package com.sorald;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class ConvertTimeZone {
    public static void main(String args[]) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date date = sdf.parse("2014-03-05 07:09:07");
        System.out.println("time in UTC " +sdf.format(date));
        sdf.setTimeZone(TimeZone.getTimeZone("IST"));
        System.out.println("Time in IST is " + sdf.format(date));
    }
}

