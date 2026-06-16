package com.sorald;
public class rgb {
    public static void main(String[] args) {
        // establish your starting conditions
        int r, g, b; // No unused "g" local variable

        // Remove this useless assignment to local variable "r". (CODE_SMELL, major)
        r = 255;

        // Increment g by 1 until it reaches 255
        for (int i = 0; i <= 255; i++) {
            g++; // Corrected assignment
            /* Do whatever you want with this
             * color here */
        }

        // De-increment r by 1 until it's 0
        for (int i = 254; i >= 0; i--) {
            r--; // Corrected assignment
            /* Do whatever you want with this
             * color here */
        }
    }
}