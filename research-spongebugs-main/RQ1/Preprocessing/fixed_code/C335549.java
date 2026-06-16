package com.sorald;

public class C335549 {
    public static void main(String[] args) {
        recursiveFunction(1, 10); // First parameter is the iteration number and 2 is total times.
    }

    private static void recusiveFunction(int iteration, int total) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= iteration; i++) {
            if (iteration < total / 2) {
                sb.append(i);
            }
        }
        if (iteration < total / 2) {
            System.out.println(sb.toString());
            recursiveFunction(++iteration, total);
        } else {
            System.out.println(sb.toString());
        }
    }
}