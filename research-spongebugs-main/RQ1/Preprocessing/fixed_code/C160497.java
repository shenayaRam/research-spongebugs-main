package com.sorald;

/**
 * Represents the status of a C160497 class.
 */
public enum STATUS {
    STARTED("STRTD"), COMPLETED("COMP");

    /**
     * Gets the string representation of the status.
     *
     * @return The status as a string.
     */
    public String getStatus() {
        return status;
    }
}