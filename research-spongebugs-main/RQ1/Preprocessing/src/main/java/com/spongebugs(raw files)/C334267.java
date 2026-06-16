package com.sorald;
public class C334267{
public static void main(String[] args) {
    // this method will display the scores of students

    //variable declaration
    int JasperAge = 20;
    double JasperHeigth = 175.5;
    int PaulaAge = 25;
    double PaulaHeigth = 190.5;
    int NicoleAge = 18;
    double NicoleHeigth = 165;

    System.out.println("Name\t "+ " Age\t " + " Height (cm)\t");
    System.out.println("\n");
    System.out.println("Jasper\t  "+JasperAge+"  \t    "+JasperHeigth);
    System.out.println("Paula\t  "+PaulaAge+"  \t    "+PaulaHeigth);
    System.out.println("Nicole\t  "+NicoleAge+" \t    "+NicoleHeigth);
    System.out.println("Average\t" +  ((JasperAge + PaulaAge + NicoleAge) /3.0) + "\t" + ((JasperHeigth + PaulaHeigth + NicoleHeigth) /3.0));
}

}
