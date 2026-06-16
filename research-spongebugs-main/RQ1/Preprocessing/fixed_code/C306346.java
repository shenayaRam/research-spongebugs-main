package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C306346() {}

public class C306346 {
    // Remove this unused "commands" private field. (CODE_SMELL, major)
    private static final String[] commands = {"bash -O expand_aliases -c 'll /'", "df -h"};
}