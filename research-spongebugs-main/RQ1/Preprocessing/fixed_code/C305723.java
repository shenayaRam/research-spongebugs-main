package com.sorald;

public class C305723 {
    // <end issue>
    private static E getEnum(Class<E> enumClass, String name){
        try {
            return Enum.valueOf(enumClass, name);
        } catch(IllegalArgumentException e) {
            return null;
        }
    }

}