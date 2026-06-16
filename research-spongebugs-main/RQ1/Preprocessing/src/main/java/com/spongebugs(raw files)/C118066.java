package com.sorald;
public class C118066{
public static double computeSumPositive(double[] numbers, int count) {
    double total = 0;
    if (count > 0) {
        if (numbers[count - 1] < 0) {
            total = numbers[count - 1] + computeSumPositive(numbers, count - 1);
        } else {
            total = computeSumPositive(numbers, count - 1);
        }
    }
    return total;
}

}
