package com.sorald;
public class C270368{
public String reverseWords(String str) {
    String reverse = "";
    for (int i = str.length()-1; i >= 0; i--) {
        reverse+=str.charAt(i);
    }       
    return reverse;
}

}
