package com.sorald;

public class C18698 {
    private static final int ROWS = 4; // <start issue>

    public static String returnWhatIsInTheArrayAsAString(char[][] array) {
        StringBuilder stringBuilder = new StringBuilder();
        
        for (char[] row : array) {
            stringBuilder.append(new String(row)).append("\n");
        }
        
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        char[][] array = {
            {1, 2, 3},
            {4, 5},
            {6, 7},
            {8, 9}
        };
        String result = returnWhatIsInTheArrayAsAString(array);
        System.out.println(result);
    }
}


This code uses a `StringBuilder` to efficiently build the string from each row of the array. This approach avoids creating multiple intermediate strings and reduces memory usage.