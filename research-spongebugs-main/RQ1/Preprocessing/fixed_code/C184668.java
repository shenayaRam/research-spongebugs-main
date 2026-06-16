package com.sorald;

public class C184668 {
    // <end issue>
    
    private C184668() {
        // do nothing
    }
    
    public static int countWords(String string, String word) {
        //get all individual words
        String[] terms = string.split(" ");
        
        //this variable counts how many times word occurs
        int count = 0;
        
        //a count variable for the loop
        int counter = 0;
        
        //loop through all the words and if we see a word that equals word we add one to the count variable
        while(counter < terms.length){
            //check if the term equals the word
            if(terms[counter].equals(word)){
                //the term matched add one to the count variable
                count++;
            }
            counter++;
        }
        
        //return the number of occurrences
        return count;
    }
}