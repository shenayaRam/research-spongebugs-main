package com.sorald;
public class C205730{
    // <end issue>

    /**
     * Get hash map key for the given int and string keys.
     *
     * @param intKey  the integer key
     * @param stringKey the string key
     * @return a hash map key
     */
    private static String getHashMapKeyFor(int intKey, String stringKey) {
        return stringKey + "|" + intKey;
    }
}