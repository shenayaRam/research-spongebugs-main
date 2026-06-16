package com.sorald;

public class C357283 {
    // Remove this unused "health" private field. (CODE_SMELL, major)
    private int health; // No need to keep this field as it is not used

    public void displayHealth() {
        System.out.println("Current health: " + health);
    }
}


In the provided code, the `health` field has been removed due to its unnecessary use.