package com.sorald;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class C152666 {
    public static double roundHalf(double number) {
        BigDecimal bd = new BigDecimal(Double.toString(number));
        int rounded = bd.setScale(0, RoundingMode.HALF_UP).intValue();
        return rounded;
    }
}