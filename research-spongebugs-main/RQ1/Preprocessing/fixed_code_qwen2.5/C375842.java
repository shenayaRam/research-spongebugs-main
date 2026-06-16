package com.sorald;

import java.math.BigDecimal;
import java.util.Arrays;

public class C375842 {
    public static void main(String[] args) {

        float[] values = { 255, 145, 234 };
        StringBuilder builder = new StringBuilder();
        int count = 0;

        for (float f : values) {
            count++;
            double a = (double) (f * 255);
            builder.append(' ').append(a);
            if (count < values.length) {
                builder.append(",");
            }
        }
        System.out.println(builder.toString());
    }

}


Explanation: The `float[] values` is converted to a `double` array, and then each element of the array is multiplied by 255. Since `doubleValue()` returns a `double`, we use a `double` variable `a`. This avoids potential precision issues with floating-point arithmetic in Java.