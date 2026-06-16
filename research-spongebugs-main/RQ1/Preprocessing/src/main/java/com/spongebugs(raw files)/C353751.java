package com.sorald;
public class C353751{
public String reverseString(final String s) {
        if (s.length() == 0)
            return s;
        // move chahctrachter at current position and then put it at the end of the string.
        return reverseString(s.substring(1)) + s.charAt(0);
    }

}
