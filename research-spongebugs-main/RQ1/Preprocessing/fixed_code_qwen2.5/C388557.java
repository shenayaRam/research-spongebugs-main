package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C388557 {
    private final int MAX_WORKER_THREADS = 10;
}

// Remove this unused "MAX_WORKER_THREADS" private field. (CODE_SMELL, major)
private static final int MAX_WORKER_THREADS = 10;