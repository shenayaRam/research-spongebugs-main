package com.sorald;
public class C43011{
public enum ChoiceEnum {

    CHOICE1("choice no. 1"),
    CHOICE2("choice no. 2"),
    MY_CHOICE("example of my choice"),
    ANTOHER_CHOICE("another choice");

    private final String description;


    private ChoiceEnum(String description) {
        this.description = description;
    }


    public String getDescription() {
        return description;
    }


}

}
