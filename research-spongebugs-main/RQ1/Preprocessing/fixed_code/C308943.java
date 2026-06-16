package com.sorald;
public class C308943{
    private C308943() {
        throw new IllegalStateException("This is an illegal constructor.");
    }
    public static Class<?> getCurrentClassStatic() {
        try {
            return Class.forName(new Throwable().getStackTrace()[0].getClassName());
        } catch (ClassNotFoundException e) {
            return null; //Shouldn't happen...
        }
    }
}