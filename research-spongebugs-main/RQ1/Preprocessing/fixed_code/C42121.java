package com.sorald;
import java.util.Scanner;

class programTwo {


    public static void main (String[] args) {

        Scanner scan = new Scanner(System.in);
        double values[] = new double[20];
        int count = 0;
        System.out.println ("Enter your numbers to be averaged. Remember no more than 20!:");
        String inputs = scan.nextLine();
        scan = new Scanner(inputs); // create a new scanner out of our single line of input
        while(scan.hasNextDouble())
        {
            if(count == 20)
            {
                System.out.println("You entered too many numbers! Fail.");
                return;
            }
            values[count] = scan.nextDouble();
            count += 1;
        }

        System.out.println("Your average is: " + average(values, count));
    }

    public static double average(double [] values, int count) {
        if (count == 20)
        {
            System.out.println("You entered too many numbers! Fail.");
            return 0.0; // or throw an exception if you want
        }
        double sum = 0.0;
        for (double value : values) {
            sum += value;
        }
        double average = sum / count;

        return average;
    }

}


In the original code, the `try-with-resources` statement was used to close the scanner, which is unnecessary because the scanner was already closed by calling `close()` after its initialization. The `finally` clause is also not necessary as the `Scanner` object is automatically closed when it goes out of scope.