package com.sorald;
public class C322083 {
  // No need for a private constructor as it is implicitly public by default.
  private C322083() {}

  public static void method() {
    try {
      // stuff which doesn't declare checked exceptions
    } catch (Throwable t) { 
      throw t; 
    }
  }
}