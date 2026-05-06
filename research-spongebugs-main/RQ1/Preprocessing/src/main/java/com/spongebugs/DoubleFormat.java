package com.sorald;
import java.text.DecimalFormat;
import java.text.NumberFormat;


public class DoubleFormat {

    public static void main(String[] args) {
        double valueD = 5E+07;
        NumberFormat format = new DecimalFormat("#");
        System.out.println(format.format(valueD));
    }

}

