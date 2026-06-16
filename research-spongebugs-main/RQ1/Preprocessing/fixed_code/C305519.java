package com.sorald;

public class C305519 {
    // <start issue>
    private int first;
    private int last;
    public C305519(int first, int last) {
        this.first = first;
        this.last = last;
    }
    // <end issue>

    public static int countOddsInRange(int [] a, int first, int last) {
        int count = 0;
        if (first <= last) {
            count += countOddsInRange(a, first + 1, last);
            if (a[first] % 2 != 0) {
                count++;
            }
        }
        return count;   
    }

}