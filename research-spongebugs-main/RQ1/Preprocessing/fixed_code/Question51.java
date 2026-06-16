package com.sorald;

import java.util.*;

public class Question51 {
    public static void main(String[] args) {
        // Remove this unused "I2" local variable. (CODE_SMELL, minor)
        double Vs = 12, V1, V2, V3, I1, I2, I3, R1 = 10, R2 = 15, R3 = 1, Rpar, PowerInR3;

        double maxResister = 0, maxPower = Double.MIN_VALUE;       

        for (int R3 = 1; R3 <= 9; R3++) {
            Rpar = (R2 * R3) / (R2 + R3);
            I1 = Vs / R1 + Rpar;
            V1 = I1 * R1;
            V2 = Vs - V1;

            // Remove this useless assignment to local variable "I2". (CODE_SMELL, major)
            I2 = V2 / R2;
            I3 = V2 / R3;
            PowerInR3 = V2 * I3;

            if (maxPower < PowerInR3) {
                maxPower = PowerInR3;
                maxResister = R3;
            }

            System.out.println("When r3 = " + R3 + " Ohms, Power in R3 = " + PowerInR3 + " watts.");
        }
        System.out.println("Max Power when Resistance is " + maxResister + " ohms is " + maxPower + " watts");
    }
}