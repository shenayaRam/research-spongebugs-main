package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C374489 {
    private static final String TABEL_NAME = "table";

    // Remove this unused "DROP_TABLE" private field. (CODE_SMELL, major)
    private static final String DROP_TABLE = "DROP TABLE IF EXISTS '" + TABEL_NAME + "';";

}

private static final String TBL_SCHEMA_NAME = "schema";

// Remove this unused "CREATE_SCHEMA" private field. (CODE_SMELL, major)
private static final String CREATE_SCHEMA = "CREATE SCHEMA IF NOT EXISTS '" + TBL_SCHEMA_NAME + "';";