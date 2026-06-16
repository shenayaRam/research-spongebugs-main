package com.sorald;
public class C83941 {
    private final int[] grades; // Declare a private array for storing the grade values

    // Initialize the private constructor with the length of the grade array
    public C83941(int[] grades) {
        this.grades = grades;
    }

    public static void count(char[] grade) {
        int numofa = 0, numofb = 0, numofc = 0, numofd = 0, numoff = 0;

        // Iterate through each character in the array
        for (char g : grade) {
            // Check if the character is 'A', 'B', 'C', 'D', or 'F'
            switch (g) {
                case 'A':
                    numofa++;
                    break;
                case 'B':
                    numofb++;
                    break;
                case 'C':
                    numofc++;
                    break;
                case 'D':
                    numofd++;
                    break;
                case 'F':
                    numoff++;
                    break;
            }
        }

        // Print the count of each type of grade
        System.out.println("A: " + numofa);
        System.out.println("B: " + numofb);
        System.out.println("C: " + numofc);
        System.out.println("D: " + numofd);
        System.out.println("F: " + numoff);
    }
}

// Example usage
public class Main {
    public static void main(String[] args) {
        int[] grades = {85, 92, 76, 89, 65};
        C83941 c83941 = new C83941(grades);
        c83941.count(grades); // Call the count method with the provided grade array
    }
}


This solution includes a private constructor to prevent implicit public one, initializes an array for grades, and provides a `count` method to calculate the number of each type of grade.