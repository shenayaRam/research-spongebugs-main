package com.sorald;
public class C159168{
public static String uniqueLetters(String s) {
   // storage for ascii characters
   char[] letters = new char[128];

   // mark counts of all letters
   for(int i = 0; i < s.length(); i++) {
      letters[ (int)s.charAt(i) ]++;
   }

   // find unique letters
   StringBuilder uniques = new StringBuilder("");
   for(int i = 0; i < letters.length; i++) {
      if ( letters[i] == 1 ) {
         uniques.append(Character.toString( (char)letters[i] ));
      }
   }

   return uniques.toString();
}

}
