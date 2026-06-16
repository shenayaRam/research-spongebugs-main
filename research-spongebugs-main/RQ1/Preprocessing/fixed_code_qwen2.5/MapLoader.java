package com.sorald;

import java.util.HashMap;
import java.util.Map;

public class MapLoader {
    private MapLoader(){} // Private constructor to hide the implicit public one.

    public static MapLoader getInstance(){
        if(map == null){
            map= new MapLoader ();
        }
        return map;
    }

    private static final Map<String, Object> map = new HashMap<>(); // Initialize the map in a static block
}