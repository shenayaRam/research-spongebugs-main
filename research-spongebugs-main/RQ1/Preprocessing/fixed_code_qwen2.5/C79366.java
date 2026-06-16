package com.sorald;
public class C79366{

private C79366() {
    // Constructor implementation goes here
}

public static int getInvisibleCharactersCount(String inputWords) {
        int invisibleCharacters = 0;

        char[] caInputWords = inputWords.toCharArray();

        for(int ctr = 0; ctr < caInputWords.length; ctr++) {
            if((caInputWords[ctr] >= 0 && caInputWords[ctr] < 33) ||
              (caInputWords[ctr] >= 127 && caInputWords[ctr] < 161)) {
                 invisibleCharacters++;
            }
        }

    return invisibleCharacters;
}

}