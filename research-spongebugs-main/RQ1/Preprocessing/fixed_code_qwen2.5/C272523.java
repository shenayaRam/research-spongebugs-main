package com.sorald;

public class C272523 {
    public <T> T castTo(Class<T> t, Object o) {
        return t.cast(o);
    }

    public <T> T castTo(T t, Object o) {
        String c = (String) castTo(t.getClass(), o);
        String d = castTo("Some String", b);

        return t.cast(c); // Ensure the cast returns the type specified in T
    }

    public void test() {
        String s = "Hello";
        Object b = s;
        String c = castTo(String.class, b);
        // <end issue>
        String d = castTo("Some String", b);

        return t.cast(c); // Ensure the cast returns the type specified in T
    }
}