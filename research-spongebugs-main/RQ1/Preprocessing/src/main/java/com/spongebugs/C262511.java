package com.sorald;
public class C262511{
public boolean isPalindrome(String[] str){
    for (int i=0;i<str.length;i++){
       if (!str[i].equals(str[str.length - i - 1])) return false;
    }
    return true;
}
}
