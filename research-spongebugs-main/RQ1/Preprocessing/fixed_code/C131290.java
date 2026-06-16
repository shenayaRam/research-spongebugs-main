package com.sorald;

import java.util.*;

class C131290 {
    private C131290() {
        // Implementation details not shown.
    }

    public static String mirror(String str) {
        StringBuilder sb = new StringBuilder(str);
        return str + sb.reverse().toString();
    }
}