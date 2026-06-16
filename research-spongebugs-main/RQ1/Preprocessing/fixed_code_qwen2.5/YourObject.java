package com.sorald;
public class YourObject {
// Remove the unused "uniqueValue" private field. (CODE_SMELL, major)
    private String uniqueValue;

    YourObject(String id) {
        this.uniqueValue = id;
    }

    // Add a constructor to accept and return an ID.
    public String getId() {
        return this.uniqueValue;
    }
}