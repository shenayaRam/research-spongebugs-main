package com.sorald;
public class C401194{
public String doubleChar(String str) {
 StringBuilder newStr = new StringBuilder("");    // created variable to store our result.
 for(int i=0;i<str.length();i++){ // loop through each char in the string.
   char add = str.charAt(i); // take out single char from the string and store it into am variable.
   newStr.append(""+add+add);     // add each character
 }
 return newStr.toString();
}

}
