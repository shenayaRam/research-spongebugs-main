package com.sorald;
public class C35670{
static String createSentence(String name, boolean isMale) {
    return String.format("I met %s, "+(isMale?"he":"she")+" was OK.", name);
    // or 
    //return String.format("I met %s, %s was OK.", name, (isMale ? "he" : "she") );
}

}
