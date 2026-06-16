package com.sorald;

public class C10787 {
    private C10787() { // <end issue>
        // Private constructor to hide the implicit public one.
    }

    // <output> 
    public static void wrapText(String text, int width) throws Exception {
        String[] words = text.split(" ");
        int acsize = 0;
        for (String word : words) {

            if (word.length() > width) {
                throw new Exception("Word longer than with!");
            }
            if (acsize + word.length() <= width) {
                System.out.print(word + " ");
                acsize += word.length() + 1;
            } else {
                System.out.println();
                System.out.print(word + " ");
                acsize = word.length() + 1;
            }
        }
    }
    // </output>
}