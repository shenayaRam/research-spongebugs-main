package com.sorald;

public class C181520{
    // <end issue>

    private C181520(int n){
        // Private constructor is not allowed in Java.
    }

    public static void printPyramid(int n){
        for(int i = 0; i<n;i++){
            for(int j = 0; j<(n-i)-1;j++)
                System.out.print("  ");
            int num = 1;
            for(int j = 0; j<((i*2)+1);j++){
                System.out.print(num + " ");
                if(j<(((i*2)+1)/2))
                    num *=2;
                else
                    num /=2;
            }
            System.out.println();
        }
    }
}