package com.sorald;
import java.sql.Connection;

public class C168168 {
    private static final Connection dbURL;

    public C168168() {
        this.dbURL = "jdbc:mysql://localhost:3306/test";
    }

    public void connect() {
        dbURL = null;
    }
}