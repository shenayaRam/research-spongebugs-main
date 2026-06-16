package com.sorald;
public class DepositCalculator {

public static final double ANNUAL_INTEREST_RATE = 1.0;
public static final int NUMBER_OF_YEARS = 5;
public static final int MONTHS_PER_YEAR = 12;
public static final int LOW_DEPOSIT_AMOUNT = 1000;
public static final int HIGH_DEPOSIT_AMOUNT = 20000;
public static final int DEPOSIT_AMOUNT_INCREMENT = 1000;

public static void main(String[] args) {

    double result = 0.0;
    double deposit = 0.0;
    double annualInterestRate = 0.0;
    int numberOfYears = 0;

    //  you need to think about this
    /*for (int i = 0; i <= HIGH_DEPOSIT_AMOUNT - DEPOSIT_AMOUNT_INCREMENT; i = i + DEPOSIT_AMOUNT_INCREMENT) {
      //  System.out.println(LOW_DEPOSIT_AMOUNT + i);

    }*/    

    //  you need to set the deposit amount, annualinterestrate and number of years

    //result = calculateAmountNoCompounding(deposit, annualInterestRate, numberOfYears);

    //  here is an example deposit is 5000, annual interest is 10 and numberofyears is 5
    result = calculateAmountNoCompounding(5000, 10, 5);



    System.out.println("result is " +result);
}

public static double calculateAmountNoCompounding(double deposit, double annualInterestRate, int numberOfYears) {
    double testValue = 0.0;
    //  you need to think about this
    //for (double j = LOW_DEPOSIT_AMOUNT; j <= HIGH_DEPOSIT_AMOUNT - DEPOSIT_AMOUNT_INCREMENT; j = j + DEPOSIT_AMOUNT_INCREMENT) {
        testValue = (deposit * (1 + .01 * numberOfYears));
    //}
    return testValue;
}

}

