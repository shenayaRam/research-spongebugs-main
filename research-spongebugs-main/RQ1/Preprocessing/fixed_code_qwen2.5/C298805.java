package com.sorald;

import java.util.Arrays;

public class C298805 {

  private C298805() {
    if (this == null) throw new AssertionError("This instance cannot be instantiated.");
  }

  public static String Esc(int n, int m) {
    m = m + 1;
    StringBuilder s = new StringBuilder();
    for (int i = 0; i < (m - 1); i++) {
      s.append('.');
    }
    if (n == m) return s.toString() + m;
    return s.append(m).append("\n").append(s).append(m);
  }

  public static void main(String[] args) {
    C298805 c298805 = new C298805();
  }
}