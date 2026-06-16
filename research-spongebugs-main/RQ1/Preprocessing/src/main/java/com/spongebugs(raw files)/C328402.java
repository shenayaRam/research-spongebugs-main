package com.sorald;
public class C328402{
public static int random(int[] numbers, double[] weights) {
    double r = Math.random();

    double sum = 0;
    for (int i = 0; i < weights.length; i++) {
        sum += weights[i];
        if (r < sum)
            return numbers[i];
    }

    return 0; // You can only get here if sum weights is less than 1
}

}
