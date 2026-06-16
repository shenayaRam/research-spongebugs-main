package com.sorald;
public class C112147{
public boolean hasLetter(String string, char afterLetter, char letter) {
    int index = string.indexOf(afterLetter);

    if (index == -1 || index == string.length() -1) {
        return false;
    }

    if (string.charAt(index+1) == letter) {
        return true;
    }
    return false;

}

}
