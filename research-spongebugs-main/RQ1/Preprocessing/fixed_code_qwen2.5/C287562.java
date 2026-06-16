package com.sorald;

import java.util.HashMap;

public class C287562 {
    private C287562() {
        // Private constructor for non-public classes
    }

    // <end issue>
    public static double showPopulation(int dayNum, double organ, double dailyIncrease) {
        if(dayNum <= 1) {
            return organ;
        } else {
            return (1 + dailyIncrease) * showPopulation(dayNum - 1, organ, dailyIncrease);
        }
    }

    public static void main(String[] args) {
        // Example usage
        System.out.println(showPopulation(5, 10.0, 2.0));
    }
}