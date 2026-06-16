package com.sorald;

public class ValueHolderClass {

    public static String valueYouWantToStore_arg;

    public static String getValue() {
        return valueYouWantToStore_arg;
    }

    public static void setValue(String value) {
        valueYouWantToStore_arg = value;
    }
}