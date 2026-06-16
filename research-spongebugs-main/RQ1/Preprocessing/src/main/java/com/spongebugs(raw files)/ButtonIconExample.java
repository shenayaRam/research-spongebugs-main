package com.sorald;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class ButtonIconExample {

    private JButton[] buttons = new JButton[64];
    //private Icon informationIcon = UIManager.getIcon("OptionPane.informationIcon");
    //private Icon errorIcon = UIManager.getIcon("OptionPane.errorIcon");
    private Icon[] icons = {UIManager.getIcon("OptionPane.informationIcon"),
                            UIManager.getIcon("OptionPane.errorIcon"),
                            UIManager.getIcon("OptionPane.warningIcon")};
    private int previousIndex;
    private Random random;

    private ActionListener buttonActions = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent ae) {
            JButton button = (JButton) ae.getSource();
            if (previousIndex == -1)
                previousIndex = Integer.parseInt(button.getActionCommand());
            else {
                Icon previousIcon = buttons[previousIndex].getIcon();
                Icon currentIcon = button.getIcon();
                buttons[previousIndex].setIcon(currentIcon);
                button.setIcon(previousIcon);
                previousIndex = -1;
            }
        }
    };

    public ButtonIconExample() {
        previousIndex = -1;
        random = new Random();
    }

    private void displayGUI() {
        JFrame frame = new JFrame("Button Icon Example");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(new GridLayout(8, 8, 5, 5));
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new JButton();
            buttons[i].setIcon(icons[random.nextInt(3)]);
            buttons[i].setActionCommand("" + i);
            buttons[i].addActionListener(buttonActions);
            contentPane.add(buttons[i]);
        }

        frame.setContentPane(contentPane);
        frame.pack();
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    public static void main(String... args) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                new ButtonIconExample().displayGUI();
            }
        };
        EventQueue.invokeLater(runnable);
    }
}

