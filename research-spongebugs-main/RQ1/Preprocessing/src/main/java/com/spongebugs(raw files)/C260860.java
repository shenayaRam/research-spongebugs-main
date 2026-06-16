package com.sorald;
public class C260860{
public static void main(String[] args){
    String sentence = "Hello truc, Hello machi, and Hello all !";
    final String word = "hello";

    System.out.println(count(sentence.toLowerCase(), word.toLowerCase()));
}

public static int count(String sentence, String word){
    int cpt = 0;
    while(sentence.contains(word)){
        cpt++;
        sentence = sentence.substring(sentence.indexOf(word) + word.length());
    }
    return cpt;
}

}
