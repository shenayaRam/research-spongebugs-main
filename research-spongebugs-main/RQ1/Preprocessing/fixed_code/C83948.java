package com.sorald;

public class C83948 {
    private int[] count; // Changed
    
    public C83948() {
        this.count = new int[5]; // Added an array of size 5
    }
    
    public static void count(char[] grade, int[] count) {
        int numofa = 0, numofb = 0, numofc = 0, numofd = 0, numoff = 0;

        for (int i = 0; i < grade.length; i++) {
            if (grade[i] == 'A') {
                numofa++;
            } else if (grade[i] == 'B') {
                numofb++;
            } else if (grade[i] == 'C') {
                numofc++;
            } else if (grade[i] == 'D') {
                numofd++;
            } else if (grade[i] == 'F') {
                numoff++;
            }   

            count[numofa - 1]++; // Changed the index by subtracting 1 from the count array
        }

        // This line is redundant, but we can still print it for verification
        System.out.println("The count of each grade: " + Arrays.toString(count));
    }
}