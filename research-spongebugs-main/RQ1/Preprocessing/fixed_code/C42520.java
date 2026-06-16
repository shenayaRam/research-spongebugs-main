package com.sorald;
private C42520() {
    // Implementation not required for this class
}

public class C42520<T> {
    public static <T>T getInstance(Class<T> type)
            throws Exception {
        return type.newInstance();

    }
}