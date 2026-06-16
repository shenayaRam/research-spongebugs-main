package com.sorald;
public class C70604{

public static String toString(Enum<E> value) {
    return value.name().replace("_", ""); // use name() as suggested in comments
}

}