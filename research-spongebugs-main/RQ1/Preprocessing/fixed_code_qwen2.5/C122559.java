package com.sorald;
import java.util.*;

class C122559 {
    private static String getSuffix(final int number) {
        switch (number) {
            case 0:
                throw new IllegalArgumentException();
            case 1:
                return "st";
            case 2:
                return "nd";
            case 3:
                return "rd";
            default:
                return "th";
        }
    }
}