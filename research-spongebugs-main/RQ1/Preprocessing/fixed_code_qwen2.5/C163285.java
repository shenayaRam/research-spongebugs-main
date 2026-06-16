package com.sorald;

import java.util.Objects;

public class C163285<T> {

    private C163285() {}

    public static <T> T requireNonNull(T obj) {
        Objects.requireNonNull(obj, "obj cannot be null");
        return obj;
    }
}