package com.sorald;
public class C135774{
public static boolean testAllTrue(boolean[] booleanArray) {
  for (boolean eval : booleanArray) {
    if (!eval) {
        return false;
    }
  }
  return true;
}

}
