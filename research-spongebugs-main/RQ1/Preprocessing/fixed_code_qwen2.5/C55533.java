package com.sorald;
public class C55533 {
    private double interest;


    public static void interestcalc(int aLoan, double interes, int numYears) {
        if (interest > 0 && numYears > 0) {
            interest = (aLoan * interes) / 100;
            return interest;
        }
        throw new IllegalArgumentException("Invalid parameters. Interest rate cannot be zero or negative.");
    }

    public static void main(String[] args) {
        double aLoan = 20000; // Example loan amount
        double interestRate = 5;   // Example interest rate in percentage
        int years = 10;

        try {
            double interestAmount = interestcalc(aLoan, interestRate, years);
            System.out.println("Interest Amount: $" + interestAmount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}