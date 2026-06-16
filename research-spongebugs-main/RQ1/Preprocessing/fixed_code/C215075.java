package com.sorald;

public class C215075 {
    private double m_roundedValue; // <end issue>

    public C215075() {
        m_roundedValue = Math.round(Double.valueOf(this.pfEmpWithoutRoundOff));
    }

    public static String roundOff(String pfEmpWithoutRoundOff) {
        // <start issue>
        return Double.toString(m_roundedValue);
        // </end issue>
    }
}