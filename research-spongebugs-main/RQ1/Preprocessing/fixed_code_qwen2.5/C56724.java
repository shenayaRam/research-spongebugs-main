package com.sorald;
private C56724() {
    // This is a private constructor and should not be called externally
    throw new UnsupportedOperationException("Cannot create an instance of " + this.getClass().getName());
}

public class C56724 {
    public static void repeatLetters() {
        String text = "dean";
        int n = 3;
        StringBuilder repeat = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            for (int j = 0; j < n; j++)
                repeat.append(text.charAt(i));
        }

        System.out.println(repeat);
    }
}