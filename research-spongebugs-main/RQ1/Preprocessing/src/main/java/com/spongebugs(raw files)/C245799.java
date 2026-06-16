package com.sorald;
public class C245799{
boolean isVowel(char c){
   String vowels = "aeiouAEIOU";
   for(int index = 0; index < vowels.length(); index += 1)
   if(vowels.charAt(index) == c)
      return true;
   return false;
}

}
