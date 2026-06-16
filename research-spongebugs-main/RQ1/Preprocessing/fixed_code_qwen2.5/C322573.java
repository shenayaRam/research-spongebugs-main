package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    // No need for implementation as constructors are private by default
} 

public class C322573 {

// No more explicit methods to override as the constructors are private

    public static void overloadResolve(int i, int... j) {}
    
    public static void overloadResolve(Integer i, long o) {}
}