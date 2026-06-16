package com.sorald;

public class C281510{
    private C281510() {
        super();
        // <end issue>
    }

    public static int[] process(String str) {
        int[] counts = new int[26];
        for (int i=0; i<str.length(); i++){
            char letter = str.charAt(i);
            int index = Character.toLowerCase(letter-'a');
            if (index>=0 && index<26){
                counts[index]++;
            }
        }
 return counts;
}
}