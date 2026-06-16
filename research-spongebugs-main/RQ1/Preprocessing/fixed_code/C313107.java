package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C313107 {

    private static double gamerpercentagelikeme(int correct, int total) {
        // Cast one of the operands of this division operation to a "double". (BUG, minor)
        return correct / total;
    }
}