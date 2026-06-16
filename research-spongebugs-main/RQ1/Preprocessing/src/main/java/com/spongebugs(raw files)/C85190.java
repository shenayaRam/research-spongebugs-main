package com.sorald;
public class C85190{
public static void main(String[] args) {
    String[][] elements = new String[][] {
            { "AA",  "AB",  "AC",  "AD" },
            { "1",  "0", "2", "0" },
            { "2",  "1",  "3",  "3" },
            { "3", "3", "0", "2" },
            { "0", "2", "1", "1" }
    };

    for (int row = 0; row < elements.length; row++) {
        for (int col = 0; col < elements[0].length; col++) {
            for (int x = col + 1; x < elements[0].length; x++) {
                System.out.print(elements[row][col] + elements[row][x] + " ");
            }
        }
        System.out.println();
    }
}

}
