package com.sorald;
public class ComplexNumber
{
    float real;          // Attribute for the real part
    float imaginary;     // Attribute for the imaginary part

    public ComplexNumber(float r, float i) // Constrctor with two parameters
    {
         real = r;       // Write the value of r into real
         imaginary = i;  // Write the value of i into imaginary
    }

    public static void main(String[] args)
    {
        // Calling the constructor, setting real to 17 and immaginary to 42
        ComplexNumber c = new ComplexNumber(17, 42);
        System.out.println(c.real); // yielding 17
        System.out.println(c.imaginary); // yielding 42
    }
}

