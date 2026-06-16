package com.sorald;
public class C290622{
public static void main(String[] args)
{
    double monthlySavings = 125.75;
    double APR = 5.65;
    int months = 15;
    int monthCount = 0;
    double placeHolder = 0;
    double totalSavings = 0;


    while (monthCount < months)  
    {
        placeHolder += monthlySavings;
        totalSavings = placeHolder * (1+APR/12/100);
        placeHolder = totalSavings;
        monthCount++;
    }

System.out.printf("Your total savings will be $%.2f", totalSavings);
}

}
