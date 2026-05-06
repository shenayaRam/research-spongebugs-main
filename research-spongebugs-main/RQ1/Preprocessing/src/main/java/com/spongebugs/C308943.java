package com.sorald;
public class C308943{
public static Class<?> getCurrentClassStatic() {
    try {
        return Class.forName(new Throwable().getStackTrace()[0].getClassName());
    } catch (ClassNotFoundException e) {
        return null; //Shouldn't happen...
    }
}

}
