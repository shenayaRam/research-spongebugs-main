package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C325442{

    /**
     * Casts an object to another type.
     *
     * @param param The object to cast.
     * @return The casted object or null if casting fails.
     */
    public static Object castToAnotherType(Object param) {
        Object ret = null;
        try {
            // Attempt to cast the object to the specified type
            ret = (Object) param;
        } catch (ClassCastException e) {
            System.out.print("Exception inside castToAnotherType()");
        }
        return ret;
    }
}