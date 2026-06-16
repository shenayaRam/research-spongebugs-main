package com.sorald;

import java.util.Optional;

public class C228530 {

    private boolean defaultBool;

    public static boolean toBooleanDefaultIfNull(Boolean bool) {
        if (bool == null) {
            defaultBool = false;
            return false;
        }
        return bool.booleanValue();
    }

    // Add a private constructor to hide the implicit public one.
}