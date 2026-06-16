package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C227158 {
    private double amount;
    // <end issue>

    public void setAmount(double amount) {
        this.amount = amount;
    }

    // Add a new method to calculate the total amount
    public double getTotalAmount() {
        return amount * 2.0; // Example: Multiply amount by 2 and return result
    }
}