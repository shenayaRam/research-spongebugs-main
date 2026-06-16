package com.sorald;
import java.util.function.BiFunction;

public class UnitConversions {
    private static final double CENTIMETERS_PER_INCH = 2.54;


    public static final BiFunction<Double, Double, Double> convertCentimetersToInches = (cM, inches) -> cM / CENTIMETERS_PER_INCH;
}