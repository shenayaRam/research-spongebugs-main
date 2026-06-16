package com.sorald;
public class C318039{
public double [] calcRoots(int a, int b, int c)
{
    double[] roots = new double[2];

    roots[0] = (-b + Math.sqrt(b * b - 4 * a * c)) / (2 * a);
    roots[1] = (-b - Math.sqrt(b * b - 4 * a * c)) / (2 * a);

    return roots;
}

}
