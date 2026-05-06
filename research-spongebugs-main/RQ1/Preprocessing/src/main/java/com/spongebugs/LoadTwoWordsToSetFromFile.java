package com.sorald;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class LoadTwoWordsToSetFromFile {

    public static void main(String[] argv) throws IOException {
        List<String> phraseSet = new ArrayList<>();
        String[] lineWords;
        String nextLine, lastLineWord = null;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(LoadTwoWordsToSetFromFile.class.getResourceAsStream("data.txt")));
        while ((nextLine = bufferedReader.readLine()) != null) {
            lineWords = nextLine.split(" ");
            for (int i = 0; i + 1 < lineWords.length; i++) {
                if (lastLineWord != null) {
                    phraseSet.add(lastLineWord + " " + lineWords[i].replaceAll("\\W", ""));
                    lastLineWord = null;
                } else {
                    phraseSet.add(lineWords[i].replaceAll("\\W", "") + " " + lineWords[i + 1].replaceAll("\\W", ""));
                }
            }
            lastLineWord = lineWords[lineWords.length - 1].replaceAll("\\W", "");
        }

        for (String p : phraseSet) {
            System.out.println(p);
        }
    }

}

