package com.sorald;
import java.math.*;
import java.util.Scanner;

public class Billing {
    static Scanner keyboard = new Scanner(System.in);

    public static BigDecimal computeBill(double bookPrice) {
        BigDecimal bookPriceTaxed = new BigDecimal(bookPrice * 1.08);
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
        BigDecimal couponSavings = new BigDecimal(bookPrice * quantity * couponInput);
// <end issue>

         System.out.println("Your books will cost $" + ((bookPriceDisp.subtract(couponSavings)).multiply(new BigDecimal(1.08))));
// <end issue>
        System.out.println("Your coupon saved you $" + couponSavings);

    }

    public static BigDecimal moneyConversion(double bookPrice, int quantity) {
        // Using BigDecimal to get correct dollars/cents.
        BigDecimal bookPriceDisp = new BigDecimal(bookPrice * quantity);
// <end issue>
        bookPriceDisp = bookPriceDisp.setScale(2, BigDecimal.ROUND_HALF_UP);
        return bookPriceDisp;
    }
}