package com.sorald;
import java.lang.Math;

public class C261837 {
    private static double getBMI(int weightInKg, int heightInCm) { 

        return weightInKg / Math.pow(((double) heightInCm / 100), 2); 
    }
}