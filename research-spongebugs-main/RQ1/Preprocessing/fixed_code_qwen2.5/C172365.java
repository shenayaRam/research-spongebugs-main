package com.sorald;

import java.util.HashSet;
import java.util.Set;

public class C172365 {
    // <start issue>
    }

    public static boolean containsOnly(String s, String only) {
        Set<Character> set = new HashSet<>();
        for (char c : s.toCharArray()) {
            set.add(c);
        }
        return set.containsAll(new HashSet<>(only.toCharArray()));
    }

    // Other methods and classes can be added here
}