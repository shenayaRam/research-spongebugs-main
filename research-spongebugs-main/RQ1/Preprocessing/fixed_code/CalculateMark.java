package com.sorald;

public class CalculateMark {

    private static final int MARK_INCREMENT = 50;

    public static CalculateMark calc = new CalculateMark();

    private CalculateMark() {
    }

    public static CalculateMark getInstance() {
        return calc;
    }

    public void addMark(boolean x) {
        // x is true if answer is right
        if (x) {
            mark += MARK_INCREMENT;
        }
        System.out.println(mark);
    }
}