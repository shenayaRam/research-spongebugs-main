package com.sorald;

public class ArrayClass {

  public ArrayClass(String[] param) {
    if (param == null || param.length < 3) {
      throw new IllegalArgumentException("param must contain at least 3 elements");
    }
  }
}