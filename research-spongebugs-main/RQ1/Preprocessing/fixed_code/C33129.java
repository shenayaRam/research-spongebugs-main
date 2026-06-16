package com.sorald;

public class C33129 {
  // Private constructor to prevent the implicit public one
  private C33129() {
    // Intentionally left empty
  }

  private static String oOo(int OoO) {
    if (OoO == 1) return "1";
    return oOo(OoO - 1) + "+" + String.valueOf(OoO);
  }
}