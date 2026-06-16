package com.sorald;

import java.util.regex.*;

class C214515 {
    private String exits;
    
    public void setExits(String e) {
        if (!e.matches("[NSEWUD ]*")) throw new IllegalArgumentException();
        this.exits = e;
    }
}