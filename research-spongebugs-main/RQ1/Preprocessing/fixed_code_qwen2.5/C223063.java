package com.sorald;
public class C223063{
    // Add a private constructor to hide the implicit public one.

    private final String DB_NAME;

    // Remove this unused "DB_NAME" private field.

    public C223063(String dbName) {
        DB_NAME = dbName;
    }

    // Get the database name
    public String getDBName() {
        return DB_NAME;
    }
}