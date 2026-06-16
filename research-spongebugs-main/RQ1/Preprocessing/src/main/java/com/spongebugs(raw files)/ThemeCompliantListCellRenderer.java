package com.sorald;
import java.awt.Color;
import java.awt.Component;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.ListCellRenderer;


@SuppressWarnings("rawtypes")
public class ThemeCompliantListCellRenderer implements ListCellRenderer {

private ListCellRenderer wrappedRenderer = new DefaultListCellRenderer();
private Color textColor = new Color(0xFFFAFA); 

@Override
public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
    @SuppressWarnings("unchecked")
    Component c = wrappedRenderer.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
    if (isSelected) {
        c.setForeground(textColor);
    }
    return c;
}

public void setSelectedForeground(Color color) {
    textColor = color;
}
}

