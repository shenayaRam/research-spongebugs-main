package com.sorald;
public class C91612 {
    // Remove the implicit public one. (VOID_FIELD, minor)
    private double[] list;

    public static boolean isSorted(double[] list) {
        boolean isSorted = true;
        for (int i = 1; i < list.length; i++) {
            if (list[i] > list[i + 1]) {
                System.out.println("Not Sorted");
                isSorted = false;
            }
        }
        return isSorted;
    }

    // Default constructor to initialize the list.
    public C91612() {
        this.list = new double[list.length];
    }
}