package com.sorald;
public class Packed {

/**
 * @param args
 */
public static void main(String[] args) {
    // TODO Auto-generated method stub
    int[] a = { 7, 7, 7, 7, 7,7, 7 };
    int tt = isPacked(a);
    System.out.println(tt);

}

private static int isPacked(int[] a) {

    int n;
    int count = 0;
    int k = 0;
    int initialindex;
    int finalindex = 0;
    for (int i = 0; i < a.length; i++) {
        if (a[i] < 0) {
            return 0;
        }
        n = a[i];
        k = 0;
        initialindex = i;
        for (int j = 0; j < a.length; j++) {
            k++;
            if (n == a[j]) {
                i++;
                finalindex = k;
                count++;
            }
        }

        if (n != count || (finalindex - initialindex) != count) {
            return 0;
        }
        i--;
        count = 0;
    }
    return 1;
 }

}

