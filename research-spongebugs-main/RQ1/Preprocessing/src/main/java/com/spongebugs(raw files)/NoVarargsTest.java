package com.sorald;
import java.util.Arrays;

public class NoVarargsTest
{
    // calculate average
    public static double average(double[] numbers)
    {

        double total = 0.0;
        // calculate total using the enhanced for statement
        for (double d : numbers)
        {
            total += d;
        }
        return total / (double)numbers.length;
    }

    // prints the wording around the array
    private static void driver(double[] numbers)
    {
        System.out.println("The average of " + Arrays.toString(numbers) + " is "+average(numbers));
    }

    public static void main(String[] args)
    {
        driver(new double[] {10});
        driver(new double[] {10, 20});
        driver(new double[] {10, 20, 30});
    }

} // end class VarargsTest

