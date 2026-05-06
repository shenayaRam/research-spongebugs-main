package com.sorald;
public class C114393{
public static void getComb(String line) {
    String words[] = line.split(" ");

    for (int i = 0; i < words.length; i++) {
        String word = "";

        for (int w = i; w < ((i + 5 < words.length) ? (i + 5) : words.length); w++) {
            word += " " + words[w];
            System.out.println(word);
        }
    }
}

}
