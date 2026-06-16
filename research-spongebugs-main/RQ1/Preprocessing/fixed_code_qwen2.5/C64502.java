package com.sorald;
public class C64502 {
    public C64502() {
        // Initialize an array of integers with a size of 3, set it to null, and then initialize the first element to 1
        pointX = new int[3];
        for (int i = 0; i < pointX.length; i++) {
            pointX[i] = 1;
        }
    }

    public static void main(String[] args) {
        // Create an instance of C64502
        C64502 c64502 = new C64502();
        // Output the array to verify its initial value
        System.out.println("Initial array: " + Arrays.toString(c64502.pointX));
    }
}