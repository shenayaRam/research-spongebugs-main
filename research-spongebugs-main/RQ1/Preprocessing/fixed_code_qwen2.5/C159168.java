package com.sorald;

public class C159168 {
   private char[] letters = new char[128];

   // Mark counts of all letters
   for (int i = 0; i < s.length(); i++) {
      letters[s.charAt(i)]++;
   }

   // Find unique letters
   StringBuilder uniques = new StringBuilder();
   for (int i = 0; i < letters.length; i++) {
      if (letters[i] == 1) {
         uniques.append(Character.toString((char)letters[i]));
      }
   }

   return uniques.toString();
}