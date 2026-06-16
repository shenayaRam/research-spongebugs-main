package com.sorald;

import java.util.Date;

public class C243252 {
    private String date1;
    private String date2;

    // Getters and setters for date1 and date2
    public String getDate1() {
        return date1;
    }

    public void setDate1(String date1) {
        this.date1 = date1;
    }

    public String getDate2() {
        return date2;
    }

    public void setDate2(String date2) {
        this.date2 = date2;
    }

    // Main method to compare dates
    public static int compareDates(String d1, String d2) {
        // Parse the date strings into Date objects
        Date date1 = new Date(date1);
        Date date2 = new Date(date2);

        // Compare the date parts
        return Integer.compare(date1.getTime(), date2.getTime());
    }
}