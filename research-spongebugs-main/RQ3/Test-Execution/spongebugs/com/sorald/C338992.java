package com.sorald;
public class C338992{
public static String formatPlainText(String sentence) 
{
    StringBuilder replacedSentence = new StringBuilder("");

    for(int i = 0; i< sentence.length() ; i++){
        char ch = sentence.charAt(i);

        if (Character.isUpperCase(ch)) {
            replacedSentence.append(ch);
        }
        else {
            replacedSentence.append(" ");
        }
    }   

    return replacedSentence.toString();
}

}
