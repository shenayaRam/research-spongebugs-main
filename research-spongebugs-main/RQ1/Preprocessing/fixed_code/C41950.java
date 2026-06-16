package com.sorald;
public class C41950 {

    private String[] givenString = str.split(" ");
    
    // no need for 'last', we can use i to count down as well...
    for (int i = givenString.length - 1 ; i >= 0; i--) { 
        result.append(givenString[i]);
    }
    return result.toString();
}