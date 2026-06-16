package com.sorald;

import java.util.HashMap;
import java.util.Map;

public class PassVariable {
    private static Map<String, String> contact = new HashMap<>();

    public void onCreate() {
        // Initialize the contact object as per your logic
        getContacts();
    }

    private void getContacts() {
        // Use contact object directly which was pre-populby onCreate method.
    }
}