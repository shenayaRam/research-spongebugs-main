package com.sorald;

class C225863 {
    public static double expm(double[][] A) {
        // Remove the call to modify this line, because this line will re-call your function.
        // Need to return Double value
        double result = 1.0;
        for (int i = 0; i < A.length; i++) {
            for (double[] row : A[i]) {
                for (int j = 0; j < row.length; j++) {
                    result *= Math.pow(row[j], A[i][j]);
                }
            }
        }
        return result;
    }
}