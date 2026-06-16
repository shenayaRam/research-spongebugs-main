package com.sorald;
public class C285362{
public boolean search(String text, String[] searchItems) {

    String[] textArray = text.split(" ");

    for(String searchitem: searchItems) {

       boolean b = false;

       for(String word : textArray) {

           if(word.equals(searchitem)) {
               b = true;
               break;
           }

        }

     // text doesn't contain searchitem
     if(!b) return false;

     }

     return true;

}

}
