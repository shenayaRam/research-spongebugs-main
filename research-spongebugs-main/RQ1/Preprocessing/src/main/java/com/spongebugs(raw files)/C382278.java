package com.sorald;
public class C382278{
public static void someMethod() {
    new SecurityManager() {
        {
            String name = getClassContext()[1].getSimpleName();
            System.err.println(name == null ? "null" : name);
        }
    };
}

}
