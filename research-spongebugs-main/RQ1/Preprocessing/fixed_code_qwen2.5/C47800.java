package com.sorald;
public class C47800{
    public static void main(String[] args) {
        java.util.Date[] testDates = new java.util.Date[] {
            new java.util.Date(114, 11, 20),
            new java.util.Date(114, 11, 21),
            new java.util.Date(114, 2, 20),
            new java.util.Date(114, 2, 21),
            new java.util.Date(114, 5, 20),
            new java.util.Date(114, 5, 21),
            new java.util.Date(114, 8, 20),
            new java.util.Date(114, 8, 21) };
        for (java.util.Date d : testDates) {
            System.out.print(d);
            System.out.print(" ");
            System.out.println(getSeasonName(d));
        }
    }

    private static String getSeasonName(
            java.util.Date date) {
        java.util.Calendar c = java.util.Calendar.getInstance();
        c.setTime(date);
        switch (c.get(java.util.Calendar.MONTH)) {
            case java.util.Calendar.MARCH:
                if (c.get(java.util.Calendar.DAY_OF_MONTH) > 20) {
                    return "Spring";
                }
                return "Winter";
            case java.util.Calendar.APRIL:
                case java.util.Calendar.MAY:
                    return "Spring";
            case java.util.Calendar.JUNE:
                if (c.get(java.util.Calendar.DAY_OF_MONTH) > 20) {
                    return "Summer";
                }
                return "Spring";
            case java.util.Calendar.JULY:
                case java.util.Calendar.AUGUST:
                    return "Summer";
            case java.util.Calendar.SEPTEMBER:
                if (c.get(java.util.Calendar.DAY_OF_MONTH) > 20) {
                    return "Autumn";
                }
                return "Summer";
            case java.util.Calendar.OCTOBER:
                case java.util.Calendar.NOVEMBER:
                    return "Autumn";
            case java.util.Calendar.DECEMBER:
                if (c.get(java.util.Calendar.DAY_OF_MONTH) < 21) {
                    return "Autumn";
                }
        }
        return "Winter";
    }
}