package com.sorald;
import java.util.ArrayList;
import java.util.Scanner;
class project02Diaz
{   
    private static Double calculate_average( ArrayList<Double> myArr )
{
    Double sum = 0.0;
    for (Double number: myArr)
    {
        sum += number;
    }
    return sum/myArr.size(); 
}

    public static void main( String[] args )
    {
        Scanner           scan  = new Scanner(System.in);
        ArrayList<Double> myArr = new ArrayList<Double>();
        int               count = 0;

        System.out.println("Enter one number at a time be averaged, you have 20 entries remaining:");

        for (String inputs = scan.nextLine() ; !inputs.matches("[qQ]")  ; inputs = scan.nextLine())
        {
        System.out.println("You have "+ String.valueOf(20 - count -1) +" number of enteries left");
        if (count == 19)
            {
                System.out.println("You entered more than 20 numbers, you suck!");
                break;
            }
            try{
                myArr.add(Double.valueOf(inputs));
                count++; 
                System.out.println("Please enter another number or press Q for your average");
            }
            catch (NumberFormatException e) {
                System.out.println("Try again you tard! You entered more than one number, or not a valid number at all.");
                continue;                   
            }      
        }
        Double average = calculate_average(myArr);
        System.out.println("Your average is: " + average);
    }
}

