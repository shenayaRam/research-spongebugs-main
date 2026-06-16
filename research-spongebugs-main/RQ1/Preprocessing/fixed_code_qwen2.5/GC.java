package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class GC {

    private Object o; 

    public void setObj(Object obj) { o = obj; } 
    public void doSomething() {
        List<Object> list = new ArrayList<>();
        // Add more objects to the list if needed
        o = new Object(); //4
        setObj(list); 
        o = new Object(); //6
        setObj(null); //7
        o=null; 
    }
}