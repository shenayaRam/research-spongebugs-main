package com.sorald;
public class C395922 {
    public static void main(String[] args) {
        String sentence = "This is String";
        String[] words = sentence.split(" ");
        StringBuilder inverted = new StringBuilder();
        
        for (String eachWord : words) {
            for (int i = 0; i < eachWord.length(); i++) {
                inverted.append(eachWord.charAt(i));
            }
            inverted.append(" ");
        }
        
        System.out.println("Inverted words in the given sentence is: " + inverted.toString());
    }
}