package com.sorald;

public class C206367 {
    private C206367() {
        // Do not allow direct instantiation of this class.
    }

    // Method to query contact by ID
    public static String getContactById(String id) {
        return "SELECT id, first_name, surname, home_number, cell_number, email FROM Contact WHERE id = ?";
    }
}