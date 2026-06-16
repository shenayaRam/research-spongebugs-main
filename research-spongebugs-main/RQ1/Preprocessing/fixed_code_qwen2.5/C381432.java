package com.sorald;
public class C381432 {

    /**
     * Get the current thread's name.
     *
     * @return The current thread's name.
     */
    public static String getCurrentThreadName() {
        return className.get();
    }
}



package com.sorald;
private static final ThreadLocal<String> className = new ThreadLocal<>();

/**
 * Get the current thread's name.
 *
 * @return The current thread's name.
 */
public class C381432 {
    public static String getCurrentThreadName() {
        return className.get();
    }
}