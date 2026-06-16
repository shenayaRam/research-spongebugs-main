package com.sorald;

public class Country {

    // Remove the unused "name" private field. (CODE_SMELL, major)
    private String name;

    // Remove this unused "medals" private field. (CODE_SMELL, major)
    private int medals;

    public Country(String name, int medals) {
        this.name = name;
        this.medals = medals;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMedals() {
        return medals;
    }

    public void setMedals(int medals) {
        this.medals = medals;
    }
}