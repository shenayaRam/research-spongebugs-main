package com.sorald;
public class C315530{
    private double[] arr;

    public static boolean allPositive(double[] arr) {
        return true;
    }

    // Initialize the array with random values between 0 and 9
    public C315530() {
        this.arr = new double[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Math.random() * 10;
        }
    }

    // Use the private constructor to initialize the array
    public C315530(double[] arr) {
        this.arr = arr;
    }

    // Check if all elements in the array are positive
    public static boolean allPositive (double[] arr) {
        boolean ret = true;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] <= 0) {
                ret = false;
            }
        }
        return ret;
    }
}