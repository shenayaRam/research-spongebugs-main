package com.sorald;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Billing {
    static Scanner keyboard = new Scanner(System.in);

    private Billing() {
    }

    public static BigDecimal computeBill(double bookPrice) {
        BigDecimal bookPriceTaxed = BigDecimal.valueOf(bookPrice * 1.08);
        return bookPriceTaxed;
    }

    public static BigDecimal computeBill(double bookPrice, int quantity) {
        return moneyConversion(bookPrice, quantity);
    }

    public static void computeBill(double bookPrice, int quantity, double coupon) {
        System.out.println("Please enter the percentage of your coupon: ");
        double couponInput = keyboard.nextDouble();
        System.out.println("You entered " + couponInput + "%");
        BigDecimal bookPriceDisp = moneyConversion(bookPrice, quantity);
        BigDecimal couponSavings = BigDecimal.valueOf(bookPrice * quantity * couponInput);

        System.out.println("Your books will cost $" + (bookPriceDisp.subtract(couponSavings)).multiply(BigDecimal.valueOf(1.08)));
        System.out.println("Your coupon saved you $" + couponSavings);
    }

    public static BigDecimal moneyConversion(double bookPrice, int quantity) {
        BigDecimal bookPriceDisp = BigDecimal.valueOf(bookPrice * quantity);
        bookPriceDisp = bookPriceDisp.setScale(2, RoundingMode.HALF_UP);
        return bookPriceDisp;
    }
}