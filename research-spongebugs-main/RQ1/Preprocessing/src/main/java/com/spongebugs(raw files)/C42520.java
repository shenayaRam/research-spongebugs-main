package com.sorald;
public class C42520{
public static <T>T  getInstance(Class<T> type)
            throws Exception {
        return type.newInstance();

    }

}
