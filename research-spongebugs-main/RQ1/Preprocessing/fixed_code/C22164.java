package com.sorald;

import java.util.Random;

public class C22164 {
    private C22164() {}

    public static String computersTurn() {
        Random random = new Random();
        double randomNum = random.nextDouble();
        if (randomNum < 0.34) {
            return "rock";
        } else if (randomNum <= 0.67) {
            return "paper";
        }
        System.out.println("The computer chooses "
                + choice);
        return choice;
    }

    public static void main(String[] args) {
        // Example usage
        String result = computersTurn();
        System.out.println(result);
    }
}