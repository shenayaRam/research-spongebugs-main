package com.sorald;
import java.awt.Color;
import java.awt.Component;
public class ComponentUtil {

public static void setBackground(Component[] components, Color color) {
    for (int i=0; i < components.length; i++) {
        components[i].setBackground(color);
    }
}

public static void setForeground(Component[] components, Color color) {
    for (int i=0; i < components.length; i++) {
        components[i].setForeground(color);
    }
}
}

