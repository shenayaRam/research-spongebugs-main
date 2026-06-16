package com.sorald;
public class C318652{
public static void main(String[] args) {
    for(int i=0;i<5;i++){
        int n = 1 + 2 * (2 - Math.abs(2 - i));
        for (int j = 0; j < n; j++)
            System.out.print("* ");
        System.out.println();
    }
}

}
