package com.sorald;
// <end issue>
public class C188875 {
    // <start issue>
    public boolean valueEquals(Number n1, Number n2) {
        return n1.longValue() == n2.longValue() && n1.doubleValue() == n2.doubleValue();
    }
}

}