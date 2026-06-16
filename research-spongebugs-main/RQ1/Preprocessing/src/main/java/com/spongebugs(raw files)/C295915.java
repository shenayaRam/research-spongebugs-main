package com.sorald;
public class C295915{
public String[] foo(String word){
    String[] consec = new String[3*word.length() - 3];
    String substr;
    int k = 0;
    for(int i = 1; i <= 3; i++){
        for(int j = 0; j <= word.length() - i; j++){
            substr = word.substring(j, j+i);
            consec[k] = substr;
            k++;
        }

    }
    return consec;
}

}
