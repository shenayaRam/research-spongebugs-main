package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C369647 {
    public static void useMyMethod(Object classAorB) throws Exception {
        classAorB.getClass().getMethod("myMethod").invoke(classAorB);
    }
}