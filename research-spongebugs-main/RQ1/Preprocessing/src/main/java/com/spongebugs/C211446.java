package com.sorald;
public class C211446{
public String stitch(String... words) {
  // String wordsAsArray[] = words;      // <-- redundant
  StringBuilder sb = new StringBuilder();
  for (int i=0; i < words.length; i++){  // <-- Less then, not less then equal
    if (i != 0) {
      sb.append(' ');                    // <-- let's add a space between the words.
    }
    sb.append(words[i]);
  }
  return sb.toString();
}

}
