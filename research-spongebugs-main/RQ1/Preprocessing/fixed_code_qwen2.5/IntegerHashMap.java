package com.sorald;
import java.util.HashMap;

public class IntegerHashMap extends HashMap<Integer,Integer> {
    private static final long serialVersionUID = 1L; // Set the serialVersionUID to ensure compatibility

    public void addValueToKey(Integer key, Integer valueToAdd){
        Integer originalValue = this.get(key);
        Integer newValue = originalValue + valueToAdd;
        this.put(key, newValue);
    }
}