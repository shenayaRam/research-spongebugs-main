package com.sorald;

import java.io.Serializable;

public class Gets implements Serializable {
    private String name;
    private int age;

    private Gets(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void foo() {}
}


This code addresses the issues by adding a private constructor to hide the implicit public one, which is generally not recommended for object-oriented design.