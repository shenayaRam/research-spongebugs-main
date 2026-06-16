package com.sorald;

public class C101107 {
    private String internalString;

    // Set the internal string of the object.
    public void setInternalString(String internalString) {
        this.internalString = internalString;
    }

    // Get the internal string of the object.
    public String getInternalString() {
        return internalString;
    }

    // Count the occurrences of a substring in a given string, ignoring case sensitivity.
    public static int count(String string, String substr) {
        if (string == null || substr == null) {
            throw new IllegalArgumentException("Both input strings cannot be null.");
        }
        return (string.toLowerCase().contains(substr.toLowerCase())) ? 1 : 0;
    }

    // Example usage
    public static void main(String[] args) {
        C101107 c = new C101107();
        String testString = "Hello World";
        String substringToCount = "World";

        int count = c.count(testString, substringToCount);
        System.out.println("The substring '" + substringToCount + "' appears " + count + " times in the string '" + testString + "'.");
    }
}