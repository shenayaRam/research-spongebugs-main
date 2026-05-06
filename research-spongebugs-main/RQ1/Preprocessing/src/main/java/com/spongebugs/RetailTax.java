package com.sorald;
import java.util.*;
public class RetailTax {
    public static void main(String[] args){
        RetailTax rt = new RetailTax();
        double monthlySales = 0;
        double countyTax = 0;
        double stateTax = 0;
        double totalTax = 0;
        System.out.println("Welcome to the tax collector program!");

        monthlySales = rt.inputData();
        countyTax = rt.calcCounty(monthlySales);
        stateTax = rt.calcState(monthlySales);
        totalTax = rt.calcTotal(countyTax, stateTax);
        rt.printData(countyTax, stateTax, totalTax);

    }
    public double inputData()
    {
        System.out.println("Enter the total sales for the month");
        Scanner input = new Scanner(System.in);
        Double monthlySales = input.nextDouble();
        return monthlySales;
    }
    public double calcCounty(double monthlySales)
    {
        Double countyTax = monthlySales * .04;
        return countyTax;

    }
    public double calcState(double monthlySales){
        Double stateTax = monthlySales * .02;
        return stateTax;

    }
    public double calcTotal(double countyTax, double stateTax)
    {
        Double totalTax = countyTax + stateTax;    
        return totalTax;

    }

    public void printData(double countyTax, double stateTax, double totalTax)
    {
        System.out.println("The county tax is " + countyTax);
        System.out.println("The state tax is " + stateTax);
        System.out.println("The total tax is " + totalTax);
    }
}

