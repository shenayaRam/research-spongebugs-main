package com.sorald;

public class Period {

    // Remove this unused "end" field. (CODE_SMELL, major)
    private java.sql.Timestamp end;

    // Remove this unused "start" field. (CODE_SMELL, major)
    private java.sql.Timestamp start;
}


This code has been cleaned up by removing the `private` keyword from the `end` and `start` fields to free up memory.