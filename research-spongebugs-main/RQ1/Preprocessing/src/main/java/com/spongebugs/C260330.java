package com.sorald;
public class C260330{
 enum AccountType {
    CHECKING(0.005), SAVINGS(0.01), MMA(0.02);
    final double rate;

    private AccountType(double rate) {
        this.rate = rate;
    }
    public double getRate() {
        return this.rate;
    }
}

}
