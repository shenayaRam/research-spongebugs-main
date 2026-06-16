package com.sorald;
public class C89574{
public int countE(String str) {

    int count = 0;

    if (str.charAt(0) == 'e') 
        count++;

    if (str.length() > 1) {
        count += countE (str.substring(1));
    }

    return count;
}

}
