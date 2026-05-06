package com.sorald;
public class C125249{
public double compute_cert (int years, double amount, double rate)
{
    double certificate = amount * Math.pow(1 + rate/100, years);
    return certificate;
}

}
