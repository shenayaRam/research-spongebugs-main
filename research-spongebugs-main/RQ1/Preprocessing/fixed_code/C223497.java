package com.sorald;
public class C223497{
    // <end issue>

    /**
     * Constructor that hides the implicit public one.
     */
    private C223497() {
        super();
    }

    static {
        theList = new Integer[4094];
        for (int i = 1; i < 4094; i++) {
            theList[i-1] = i;
        }
    }

    // Other methods and logic
}