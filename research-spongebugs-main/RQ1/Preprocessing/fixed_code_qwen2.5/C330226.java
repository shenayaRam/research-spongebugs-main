package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
class Storage {
    private static final String DATE_FILLED = "No specific date filled; please specify";
    
    public static String dateFilled;
    
    // ... rest of your data
}