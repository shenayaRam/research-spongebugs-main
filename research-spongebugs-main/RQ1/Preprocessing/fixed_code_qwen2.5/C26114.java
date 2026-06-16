package com.sorald;

public class C26114 {
    private C26114() {
        // Private constructor to hide the implicit public one.
    }

    // <end issue>

    public static void printArrayAndIntegerCount(Integer[] array, String filename) {
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (Integer i : array) {
            if (i != null) {
                count++;
                sb.append("index = ").append(i).append(", element = ").append(array[i]).append("\n");
            } else {
                break;
            }
        }
        System.out.println("number of integers in file \"" + filename + "\" = " + count);
        System.out.println(sb);
    }
}