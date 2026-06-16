package com.sorald;
public class C265154{
public static void main(String[] args){
    int rows=3;
    mirrorTriangle(rows);
}

public static void mirrorTriangle(int n){

    for (int i = 0 ; i < n + 1 ; i++) {

        renderLine(i);
    }

    for (int i = n ; i > 0 ; i--) {

        renderLine(i);
    }
}

private static void renderLine(int n) {

    int j = n * (n - 1) / 2 + 1;
    int k = j + n;

    while (j < k) {

        System.out.print(j);
        j++;
        if (j < k) System.out.print('*');
    }

    System.out.println();
}

}
