package com.sorald;
public class C73212{
public String reverse(String s){
    String alreadyReversed = "";
    for(int i=0; i<s.length(); i++){
        //perform the following until count i is as long as string s
        char thisCharacterInTheString = s.charAt(i); // for i==0 returns first 
                                                     // character in passed String
        alreadyReversed = thisCharacterInTheString + alreadyReversed;
    }
    return alreadyReversed;
}

}
