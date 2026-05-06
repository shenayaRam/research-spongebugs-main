package com.sorald;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JPanel;

public class ListButtonPanel extends JPanel {

    private List<JButton> buttons = new ArrayList<>();

    public ListButtonPanel() {

        this.setPreferredSize(new Dimension(800, 600));
        for(int i = 1; i <= 36; i++) {
            buttons.add(new JButton("Button-" + i));
        }

        this.setLayout(new GridLayout(6, 6));
        for(JButton button : buttons) {
            this.add(button);
        }
    }
}

