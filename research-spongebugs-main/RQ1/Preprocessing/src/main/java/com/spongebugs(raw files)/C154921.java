package com.sorald;
import java.awt.*;
import javax.swing.*;
import javax.swing.event.*;

class TimeBeforeClass {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JPanel gui = new JPanel(new FlowLayout(FlowLayout.LEFT, 3,3));
                gui.add(new JLabel("Show"));
                final JLabel output = new JLabel("Output..");
                final JSpinner sp = new JSpinner(
                        new SpinnerNumberModel(15,0,20,1));
                sp.addChangeListener(new ChangeListener() {

                    @Override
                    public void stateChanged(ChangeEvent e) {
                        output.setText(sp.getValue() + " minutes.");
                    }
                });
                gui.add(sp);
                gui.add(new JLabel("minutes before class"));

                JPanel mainUI = new JPanel(new BorderLayout(5, 5));
                mainUI.add(output, BorderLayout.PAGE_END);
                mainUI.add(gui);

                JOptionPane.showMessageDialog(null, mainUI);
            }
        });
    }
}

