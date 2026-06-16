package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class ListItemObject {
    private String data;
    
    // Private field for sound settings
    private int[] soundSettings;

    public ListItemObject(String data, Class clazz, int[] soundSettings) {
        this.data = data;
        this.clazz = clazz;
        this.soundSettings = soundSettings;
    }

    // Getter for sound settings
    public int[] getSoundSettings() {
        return soundSettings;
    }

    // Setter for sound settings
    public void setSoundSettings(int[] soundSettings) {
        this.soundSettings = soundSettings;
    }
}