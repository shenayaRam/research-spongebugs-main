package com.sorald;
public class C72594 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C72594() {}

    public static void NumPyramid(int i, int j) {
        for (; i <= 7; i++) {
            for (; j <= i; j++) {       
               System.out.print(j + " ");
            }
        } 
    }
}