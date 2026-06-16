package com.sorald;
import java.awt.Color;
import java.util.prefs.Preferences;

private static Preferences preferences = 
                     Preferences.userRoot().node("myappname.ColorPreferences");

public class MyPrefs {
    private static Preferences preferences = 
                     Preferences.userRoot().node("myappname.ColorPreferences");
    
    // Store the background color
    public static void storeBackground(Color background) {
        preferences.putInt("background", background.getRGB());
    }
    
    // Retrieve the background color
    public static Color retrieveBackground() {
        int color = preferences.getInt("background", Color.WHITE.getRGB()); 
        return new Color(color);
    }
}