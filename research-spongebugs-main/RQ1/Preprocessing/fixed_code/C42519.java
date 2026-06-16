package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C42519<T> {
    private C42519() { // Make the constructor private to prevent instantiation
        throw new RuntimeException("This class is not meant to be instantiated directly.");
    }

    public static <T> T cst(Class<? extends T> clazz)
    {
        try 
        {
            return clazz.newInstance();
        }
        catch (InstantiationException | IllegalAccessException e) 
        {
            return null;
        }
    }
}