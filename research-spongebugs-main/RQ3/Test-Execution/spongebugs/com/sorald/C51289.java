package com.sorald;
public class C51289{
public String longestSequenceOfChar(String str){
    StringBuilder interimresult = new StringBuilder("");
    String result="";              //final result
    for(int i=0;i<str.length();i++){
        char ch=str.charAt(i);
        interimresult.append(ch);       //add the letter once
        for(int j=i+1;j<str.length();j++){
            char ch1=str.charAt(j);
            if(ch!=ch1){
                break;
            }
            interimresult.append(ch);
        }
        if(interimresult.length()>result.length())//store the result if it is longer 
            result = interimresult;
        interimresult = new StringBuilder(new StringBuilder(""));                   //clear to continue with the next letter
    }
    return result;
}

}
