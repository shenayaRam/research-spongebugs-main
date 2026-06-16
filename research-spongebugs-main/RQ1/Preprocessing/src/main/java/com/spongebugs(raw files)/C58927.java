package com.sorald;
public class C58927{
private String calculcateTotal(double price, String amount) {
    int actualAmount = Integer.parseInt(amount);
    double totalAmount = (price * actualAmount);
    return String.valueOf(totalAmount);
}

}
