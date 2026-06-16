package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C403303 {
    private String DATABASE_NAME;

    // Remove this unused "DATABASE_NAME" private field. (CODE_SMELL, major)
    public static final String DATABASE_NAME = "mydb.db";
}