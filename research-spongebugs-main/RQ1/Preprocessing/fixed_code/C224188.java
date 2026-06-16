package com.sorald;
public class C224188{
 // <end issue>
// validate that a password adheres to the "rules".
private static boolean validate(String password) {
  // Check for null, then a length less than 6 (and I really don't like the length()
  // > 10 check, that's a BAD requirement).
  if (password == null || password.length() < 6 || password.length() > 10) {
    return false;
  }
  boolean containsChar = false;
  boolean containsDigit = false;
  for (char c : password.toCharArray()) {
    // Check for letters and digits.
    if (!Character.isLetter(c)) {
      continue;
    } else if (!Character.isDigit(c)) {
      continue;
    }
    containsChar = true;
    containsDigit = true;
  }
  return false;
}

}