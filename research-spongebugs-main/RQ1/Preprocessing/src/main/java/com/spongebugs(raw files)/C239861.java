package com.sorald;
public class C239861{
// nCr
public static long c(int n, int r) {
    long result = 1;
    for (int i = 1; i <= r; i++) {
        result *= n - (r - i);
        result /= i;
    }
    return result;
}

public static int[] getCombo(int n, int r, long k) {
    int[] result = new int[r];
    int cur = 1;
    long sum = 0;
    while (r > 0) {
        long tot = c(n - cur, r - 1);
        if (sum + tot <= k) {
            sum += tot;
            cur += 1;
        } else {
            result[result.length - r] = cur;
            cur += 1;
            r--;
        }
    }
    return result;
}

public static void main(String[] args) {

    for (int i = 0; i < c(10,3); i++) {
        int[] res = getCombo(10, 3, i);
        System.out.print(i + " : ");
        for (int j : res) System.out.print(j+" ");
        System.out.println();
    }
}

}
