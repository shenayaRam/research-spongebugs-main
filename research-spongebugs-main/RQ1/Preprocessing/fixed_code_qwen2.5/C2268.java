package com.sorald;

import java.util.Arrays;
import java.util.Collections;

public class C2268 {
  private static float ratioNumbers(final String input) {
    return Arrays.stream(input.chars())
        .filter(c -> Character.isDigit(c))
        .count() / (float)input.length();
  }
}