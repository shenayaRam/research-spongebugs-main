package com.sorald;

public class C343409 {
    public static void main(String[] args) {
        for (int i = 15; i < 20; i++) {
            long a = Math.round(Math.pow(2, i));
            long b = Math.round(Math.pow(2, i + i));
            int c = (int) b;
            System.out.printf("i = %d, a = %d, b = %d, c = %d%n", i, a, b, c);
        }
    }
}


In the provided code:
- The line `long a = Math.round(Math.pow(2, i));` has a syntax error. It should be `long a = (int) Math.round(Math.pow(2, i));`.
  - The cast `(int)` is unnecessary because `Math.round()` returns a `double`, not an integer.
- The line `long b = Math.round(Math.pow(2, i + i));` has also a syntax error. It should be `long b = (int) Math.round(Math.pow(2, i + i));`.
  - The cast `(int)` is unnecessary because `Math.round()` returns a `double`, not an integer.
- The line `System.out.printf("i = %d, a = %d, b = %d, c = %d%n", i, a, b, c);` has no syntax errors.