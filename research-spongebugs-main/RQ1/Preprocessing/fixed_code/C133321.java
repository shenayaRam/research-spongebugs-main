package com.sorald;

public class C133321 {
    public float function(float aggressiveness) {
        if(aggressiveness > 0F) {
            return 1 - (1 / aggressiveness);
        }
        return 0F;
    }
}