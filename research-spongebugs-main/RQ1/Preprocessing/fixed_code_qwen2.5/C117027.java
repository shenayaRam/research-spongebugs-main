package com.sorald;

import java.util.HashMap;
import java.util.Map;

public class C117027 {
    public static void main(String[] args) {
        //Block 1
        String outside = "outside";
        //Block 2
        String value = "in block";
        //Main method to demonstrate the problem
        System.out.println("Outside: " + outside);
        System.out.println("Value: " + value);
    }
}

class Value {
    public void setValue(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}