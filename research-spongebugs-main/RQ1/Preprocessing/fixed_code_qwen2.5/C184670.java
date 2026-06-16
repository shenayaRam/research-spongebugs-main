package com.sorald;

public class C184670 {
    // <end issue>
    static int lastVar = 0;
    public static String countWords(String string, String word) {
        //get all individual words
        String[] terms = string.split(" ");
        //this variable counts how many times word occurs
        int count = 0;
        //a count variable for the loop
        int counter = 0;

        StringBuffer sb = new StringBuffer();
        sb.append("1");
        //loop trough all the words and if we see a word that equals word we add one to the count variable
        while(counter < terms.length){
            //check if the term equals the word
            if(terms[counter].equals(word)){
                //the term matched add one to the count variable
                count++;
                sb.append(" " + word + (count + 1 + lastVar));
            }
            counter++;
        }
        lastVar += count + 1;
        //return the number of occurrences
        return sb.toString();
    }

}