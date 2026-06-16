package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C336166 {

/**
* @param number the number you want the factor to be close to
* @param max the number you want the result to be a factor of
*/
private static int getClosestFactor(int target, int number) {
    for (int i = 0; i < number; i++) {
        if (number % (target + i) == 0) {
            return number + i;
        } else if (number % (target - i) == 0) {
            return target - i;
        }
    }
    return number;
}

// Fix the following issue: The line 'return getClosestFactor(target, number);' is not reachable due to the missing return statement.