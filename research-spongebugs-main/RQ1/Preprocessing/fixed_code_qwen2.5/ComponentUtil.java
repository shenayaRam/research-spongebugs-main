package com.sorald;
import java.awt.Color;
import java.awt.Component;

public class ComponentUtil {

    private Component[] components;

    // Constructor to initialize the array
    public ComponentUtil() {
        this.components = new Component[10];
        for (int i=0; i < 10; i++) {
            components[i] = null;
        }
    }

    public static void setBackground(Component[] components, Color color) {
        for (int i=0; i < components.length; i++) {
            if (components[i] != null) {
                components[i].setBackground(color);
            }
        }
    }

    public static void setForeground(Component[] components, Color color) {
        for (int i=0; i < components.length; i++) {
            if (components[i] != null) {
                components[i].setForeground(color);
            }
        }
    }

    // Method to clear the array of components
    public static void clearComponents() {
        for (Component component : components) {
            if (component != null) {
                component.setBackground(null);
                component.setForeground(null);
            }
        }
    }
}