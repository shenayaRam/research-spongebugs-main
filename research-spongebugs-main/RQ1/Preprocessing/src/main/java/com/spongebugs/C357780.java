package com.sorald;
public class C357780{
 public void display(final String s) { // <-- you *could* make `s` final
    if (s == null || s.length() < 1) return;
    final char c = s.charAt(0);
    System.out.print(c); // <-- why put each char on a new line?
    if (s.length() > 1) {
        display(s.substring(1)); // <-- recurse.
    } else {
        System.out.println(); // <-- last char. new line.
    }
}

}
