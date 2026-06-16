package com.sorald;
private C71542() {
  // Private constructor for encapsulation
}

public class C71542 {
  public static String valueOf(Object paramObject) {
    return paramObject == null ? "null" : paramObject.toString(); // toString() method is called
  }

  private Object obj;

  public C71542(Object obj) {
    this.obj = obj;
  }
}