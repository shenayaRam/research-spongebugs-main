package com.sorald;

public class C118479 {
    // <end issue>
    public static int indexOf(char ch, String str) {
        // Returns the index of the of the character ch
    }
    if (str == null || str.equals("")) {
// <end issue>
        // character not found; return -1
        return -1;
    } else if (ch == str.charAt(0)) {
        // found; return 0 because it is at the start of str
        return 0; 
    }
    // recursive step
    int subIndex = indexOf(ch, str.substring(1));
    return subIndex == -1 ? -1 : 1 + subIndex;
}

}