package com.sorald;
public class C125244{
// add the type - "double"
private double certificate;

// specify the signature.
public double compute_cert(int years, double amount, double rate) 
{
  certificate = amount * Math.pow(1 + rate / 100, years);
  return certificate;
}

}
