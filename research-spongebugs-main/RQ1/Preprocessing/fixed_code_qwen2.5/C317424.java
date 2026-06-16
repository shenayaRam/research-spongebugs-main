package com.sorald;

public class C317424 {
    private int upLimit = 1024;

    public static void perfectPyramid() {
        int upLimit = 1024;
        int blankFieldWidth = String.valueOf(upLimit).length() + 1; // if upLimit is 3-digit, the blank field will be 4-blanks
        String blank = new String(new char[blankFieldWidth]).replace("\0", " "); //one-liner for creating a String by repeating another String a given number of times
        String numPart = "1" + new String(new char[blankFieldWidth - String.valueOf(blankFieldWidth - 1).length()]).replace("\0", " ");
        String previous = "-"; // dummy initial value
        for (int i = 1; i <= upLimit; i = i * 2) {
            int countOfBlankFields = (int) (Math.log(upLimit / i) / Math.log(2)); // the count of blank columns per row (one side only)
            String dynSpacer = new String(new char[blankFieldWidth - String.valueOf(i).length()]).replace("\0", " ");
            numPart = numPart.replace(previous,  previous + i + dynSpacer + previous);
            String blanks = new String(new char[countOfBlankFields]).replace("\0", blank);
            String row = blanks + numPart + blanks;
            previous = i + dynSpacer;
            System.out.println(row);
        }
    }
}