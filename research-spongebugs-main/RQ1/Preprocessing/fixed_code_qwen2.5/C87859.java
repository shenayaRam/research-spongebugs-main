package com.sorald;
public class C87859 {
    public static void main(String[] args) {
        String sampleText = new String("first\nsecond\n\r");
        String [] blocks = sampleText.split("\n{1,}[\r]?");

        for (String block : blocks) {
            System.out.println(block);
        }
    }
}


In the provided code, a `String` constructor is removed.