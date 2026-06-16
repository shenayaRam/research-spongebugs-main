package com.sorald;


public class FindMonthByTotalNumberOfDays {
    public static void main(String[] args) {
        int input = 89;
        int monthDigit = extractMonthDigit(input);
        System.out.println("Total number of days " + input + " lies in month " + monthDigit + ".");
    }

    private static int extractMonthDigit (int totalNumberOfDays) {
        int result = -1;
        if(isInBetween(1, 31, totalNumberOfDays)) result = 0;
        else if(isInBetween(32, 59, totalNumberOfDays)) result = 1;
        else if(isInBetween(60, 90, totalNumberOfDays)) result = 2;
        else if(isInBetween(91, 120, totalNumberOfDays)) result = 3;
        else if(isInBetween(121, 151, totalNumberOfDays)) result = 4;
        else if(isInBetween(152, 181, totalNumberOfDays)) result = 5;
        else if(isInBetween(182, 212, totalNumberOfDays)) result = 6;
        else if(isInBetween(213, 243, totalNumberOfDays)) result = 7;
        else if(isInBetween(244, 274, totalNumberOfDays)) result = 8;
        else if(isInBetween(275, 304, totalNumberOfDays)) result = 9;
        else if(isInBetween(305, 335, totalNumberOfDays)) result = 10;
        else if(isInBetween(336, 366, totalNumberOfDays)) result = 11;
        return result;
    }

    private static boolean isInBetween(int min, int max, int days) {
        boolean isInBetween = false;
        if(days >= min && days <= max) {
            isInBetween = true;
        }
        return isInBetween;
    }
}

