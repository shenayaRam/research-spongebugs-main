package com.sorald;
public class C244963{
private double balance = -10;

private String[] negativeWaring = { "", "Withdrawing negative amnt!\n" };
private String[] exceedWaring = { "", "Withdrawing exceeds balance!\n" };

public static int isNegative(double d) {
    long bits = Double.doubleToLongBits(d);
    bits = bits >>> 63;
    return (int) bits;
}

void withdraw(double amnt) {
    int negative = isNegative(amnt);
    int exceed = isNegative(balance - amnt);

    exceed *= 1 - negative; // only apply exceed flag if amnt is positive
    System.out.print(negativeWaring[negative]);
    System.out.print(exceedWaring[exceed]);
    balance += amnt * negative * exceed;
}

}
