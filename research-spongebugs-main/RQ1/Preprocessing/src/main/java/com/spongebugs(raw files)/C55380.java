package com.sorald;
public class C55380{
public double sum(double n1, double n2) {
    double sum;
    sum = n1 + n2;
    return sum;
} // sum is no longer visible to anything else
// the variable was used and garbage collected within the sum() method.

}
