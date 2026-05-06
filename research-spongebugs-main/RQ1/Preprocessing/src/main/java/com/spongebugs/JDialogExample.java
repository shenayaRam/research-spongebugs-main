package com.sorald;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class JDialogExample extends JFrame {

    public JDialogExample() {
        JButton exit = new JButton("Do you want to Exit?");
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new HelloDialog(JDialogExample.this, true);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(exit);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private class HelloDialog extends JDialog {

        public HelloDialog(final JFrame frame, boolean modal) {
            super(frame, modal);

            JButton exit = new JButton("EXIT");
            JButton cancel = new JButton("CANCEL");

            setLayout(new GridLayout(2, 1));
            JPanel panel = new JPanel();
            panel.add(exit);
            panel.add(cancel);

            add(new JLabel("Do you want to exit?", JLabel.CENTER));
            add(panel);

            exit.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.exit(0);
                }
            });
            cancel.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    dispose();
                }
            });

            pack();
            setLocationRelativeTo(frame);
            setVisible(true);

        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new JDialogExample();
            }
        });
    }
}

