package com.sorald;
public class C221056{
public char[] toCharacterArray( String s ) {

   char[] array = new char[s.length()];
   for (int i = 0; i < s.length(); i++) {
      array[i] = s.charAt(i);
   }

   return array;
}

}
