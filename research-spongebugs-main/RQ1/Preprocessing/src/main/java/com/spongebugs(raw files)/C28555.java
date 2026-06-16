package com.sorald;
public class C28555{
public static boolean isPalindrome(String word) {
 if(word.length() == 0 || word.length() == 1)
     return true; // If length is 0 or 1 then it is palindrome

 if(word.charAt(0) == word.charAt(word.length()-1))
     return isPalindrome(word.substring(1, word.length()-1));
     //Check the first and last char of the string if they are same
     //then continue the same for a substring by removing the first
     //and last character. And continue this until the string completes

 return false; //I fthe case doesn't match

}

}
