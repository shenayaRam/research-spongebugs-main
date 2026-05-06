package com.sorald;
public class C388371{
private static boolean isInOrder (String word) {
    char curr;
    char prev = word.charAt(0);
    for (int i = 1; i < word.length(); ++i) {
        curr = word.charAt(i);
        if (curr < prev) {
            return false;
        }
        prev = curr;
    }
    return true;
}

}
