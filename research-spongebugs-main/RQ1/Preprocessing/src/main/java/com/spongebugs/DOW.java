package com.sorald;
import java.util.*;

public class DOW
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter Your Birthdate");
        System.out.print("Day : ");
        int day = scn.nextInt();
        System.out.print("Month : ");
        int month = scn.nextInt();
        System.out.print("Year : ");
        int year = scn.nextInt();
        scn.close();

        Calendar cal = Calendar.getInstance();
        cal.set(year, month-1, day);
        if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.MONDAY)
        {
            System.out.println("Your Birthdate : " + "Monday - " + day + "/" + month + "/" + year);
        }
        if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.TUESDAY)
        {
            System.out.println("Your Birthdate : " + "Tuesday - " + day + "/" + month + "/" + year);
        }
        if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.WEDNESDAY)
        {
            System.out.println("Your Birthdate : " + "Wednesday - " + day + "/" + month + "/" + year);
        }
        if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.THURSDAY)
        {
            System.out.println("Your Birthdate : " + "Thursday - " + day + "/" + month + "/" + year);
        }
        if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY)
        {
            System.out.println("Your Birthdate : " + "Friday - " + day + "/" + month + "/" + year);
        }
        if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY)
        {
            System.out.println("Your Birthdate : " + "Thursday - " + day + "/" + month + "/" + year);
        }
        if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY)
        {
            System.out.println("Your Birthdate : " + "Sunday - " + day + "/" + month + "/" + year);
        }
    }
}

