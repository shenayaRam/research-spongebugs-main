package com.sorald;
private C72596() {
}

public class C72596 {
    public static void NumPyramid(int max) {
        for (int i=1; i<=max; ++i) {
            for (int j=i; j<=max-i; --j)
                System.out.println(j + " "); 
            System.out.println();
        }
    }
}