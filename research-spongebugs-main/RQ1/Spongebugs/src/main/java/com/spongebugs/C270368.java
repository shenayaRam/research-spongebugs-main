package com.sorald;
public class C270368{
public String reverseWords(String str) {
    StringBuilder reverse = new StringBuilder("");
    for (int i = str.length()-1; i >= 0; i--) {
        reverse.append(str.charAt(i));
    }       
    return reverse.toString();
}

}
