package com.sorald;

class C69424 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C69424() {
        throw new UnsupportedOperationException("This class is not intended for instantiation.");
    }

    public static String valueOf(Object obj) {
        return (obj == null) ? "null" : obj.toString();
    }
}