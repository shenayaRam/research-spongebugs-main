package com.sorald;
private C388522() {
    // Private constructor is not recommended.
}

public class C388522 {

    public static String roundOff(double num) {
        double acc = 20;
        String fmt = "%.2f";
        num *= acc;
        num = Math.ceil(num);
        num /= acc;
        return String.format(fmt, num);
    }
}


In the original code, there is a private constructor in the class `C388522`. This constructor seems unnecessary and should be removed to avoid potential issues.