package com.sorald;
public class C269525{
public String findInArray(int[] arrValues, int userInput){
    for(int element : arrValues) {
        if(element == userInput) {
            return "it found";
        } 
    }
    return "not found";
}

}
