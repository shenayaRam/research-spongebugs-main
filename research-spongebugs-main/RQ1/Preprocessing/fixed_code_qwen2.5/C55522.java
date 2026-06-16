package com.sorald;

public class C55522 {
    private double amount;


    public static double calculatePayment(double amount, double interest, double years) {
        this.amount = amount;
        return calculatePayment(amount, interest, years);
    }
}