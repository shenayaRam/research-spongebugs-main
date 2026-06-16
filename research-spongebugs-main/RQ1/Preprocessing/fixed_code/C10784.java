package com.sorald;

public class C10784 {
    private static final int MAX_WIDTH = 256; // Define a constant for the maximum width

    public static void wrapText(String text, int width) {
        if (text == null || width <= 0) {
            throw new IllegalArgumentException("width must be greater than 0");
        }

        int count = 0;
        String[] words = text.split("\\s+");

        for (String word : words) {
            if (count + word.length() >= width) {
                System.out.println();
                count = 0;
            }

            System.out.print(word);
            System.out.print(' ');

            count += word.length() + 1;
        }
    }
}