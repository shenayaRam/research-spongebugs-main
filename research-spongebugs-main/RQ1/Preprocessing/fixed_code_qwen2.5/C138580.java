package com.sorald;
public class C138580{
// <end issue>
private C138580() {
    // Private constructor to make sure no public instance exists
}

public static boolean findWord(String s, String[] words) {
    for(String word : words) {
            if (s.equals(word))
                return true;
    }

    return false;
}
}