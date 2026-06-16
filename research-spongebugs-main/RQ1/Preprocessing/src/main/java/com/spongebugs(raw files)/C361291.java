package com.sorald;
public class C361291{
public static int wordCount(String s) {
    int counter = 0;
    s = s.trim(); //edit

    for (int i = 0; i <= s.length() - 1; i++) {
        if (Character.isLetter(s.charAt(i))) {
            counter++;
            for (; i <= s.length() - 1; i++) {
                if (s.charAt(i) == ' ') {
                    counter++;
                }
            }

        }

    }
    return counter;
}

}
