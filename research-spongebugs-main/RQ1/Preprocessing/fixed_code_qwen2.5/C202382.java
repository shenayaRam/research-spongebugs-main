package com.sorald;

import java.util.*;

class C202382 {
    private int[] nums; // <start issue>
    public boolean ascending; // <end issue>

    public C202382() {
        if (nums == null) {
            throw new NullPointerException("Array cannot be null");
        }
        Arrays.sort(nums);
        this.ascending = true;
    }

    // Other methods...
}