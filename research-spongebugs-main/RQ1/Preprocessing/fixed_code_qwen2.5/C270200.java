package com.sorald;

import java.util.Properties;

public class C270200 {
    private static final Properties properties;
    
    public C270200() {
        try {
            this.properties = new Properties();
            // <end issue>
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize properties", e);
        }
    }

    public String getRelativPathToProperties() {
        return properties.getProperty("RELATIVE_PATH_TO_PROPERTIES");
    }

    public String getRelativeLogPath() {
        return properties.getProperty("RELATIVE_LOG_PATH");
    }

}