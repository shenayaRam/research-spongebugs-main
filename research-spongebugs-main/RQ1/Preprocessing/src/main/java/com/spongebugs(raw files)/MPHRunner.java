package com.sorald;
import java.util.Scanner; 
import static java.lang.System.*;
import static java.lang.Math.*;

public class MPHRunner
{
    public static void main( String[] args )
    {
        Scanner keyboard = new Scanner(in);

        out.print("Enter the distance :: ");
        int dist = keyboard.nextInt();

        out.print("Enter the hours :: ");
        int hrs = keyboard.nextInt();

        out.print("Enter the minutes :: ");
        int mins = keyboard.nextInt();

        MilesPerHour test = new MilesPerHour(dist, hrs, mins);
        test.setNums(dist, hrs, mins);
        test.calcMPH();
        test.print();
        }
}

 class MilesPerHour
{
    private int distance, hours, minutes;
    private double mph;
    MPHRunner one= new MPHRunner();

    public MilesPerHour(int dist ,int hrs,int mins)
    {
        setNums(dist,hrs,mins);
        mph=0.0;
    }
    public void setNums(int dist, int hrs, int  mins)
    {
        minutes=mins;
        hours=hrs;
        distance=dist;
    }


    public void calcMPH()
    {
        mph= distance /(hours*60+minutes)/60;
    }

    public void print()
    {System.out.print("Your speed is"+mph);
    }
}

