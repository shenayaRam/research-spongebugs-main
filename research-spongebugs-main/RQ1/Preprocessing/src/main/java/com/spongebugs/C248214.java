package com.sorald;
public class C248214{
   public static void main(String[] args) {
        String s = "Balance: $10000.003";
        System.out.println(s.matches("Balance: \\$\\d+(\\.\\d+)?$"));
    }

}
