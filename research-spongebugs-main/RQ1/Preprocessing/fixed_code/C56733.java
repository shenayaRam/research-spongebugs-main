package com.sorald;

public class C56733 {
    private C56733() {}

    public static void repeatLetters() {
        String text = "dean";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            sb.append("$1");
        }
        System.out.println(text.replace("a", sb.toString()));
    }
}