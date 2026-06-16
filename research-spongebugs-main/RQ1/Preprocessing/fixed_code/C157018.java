package com.sorald;

public class C157018 {
    private static final String QUERY_STRING = "SELECT " +
        // <end issue>
            "table1.*, " +
            "table2.someColumn " +
        "FROM " +
            "table1 " +
        "LEFT JOIN " +
            "table2 " +
        "ON " +
            "table1.column1 = table2.column2 " +
        "WHERE " +
            "date > today";

    // Additional code here
}