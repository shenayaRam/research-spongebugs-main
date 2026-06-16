package com.sorald;

import java.util.*;

public class C73175 {
  public String reverse(String s) {
    StringBuilder sb = new StringBuilder(); // Use a StringBuilder instead. (CODE_SMELL, minor)
    for (int i = 0; i < s.length(); i++) { // Replace "i" with "index"
      sb.append(s.charAt(i)); // Append the character at index i to StringBuilder
    }
    return sb.toString(); // Convert StringBuilder to String
  }

}