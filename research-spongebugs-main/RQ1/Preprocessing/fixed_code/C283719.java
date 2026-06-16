package com.sorald;

import java.util.*;

class C283719 {
    private static final Set<String> propertiesToPass = new HashSet<>();

    // <start issue>
    public C283719() {
        if (propertiesToPass.isEmpty()) {
            throw new IllegalStateException("No properties to pass");
        }
        for (String prop : propertiesToPass) {
            String value = System.getProperty(prop);
            propertiesToPass.add(value); // <end issue>
        }
    }
}