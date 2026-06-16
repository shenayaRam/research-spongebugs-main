package com.sorald;
import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class TimerButton {

     public static void main(String[] args) {
        new TimerButton();
    }

    public TimerButton() {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (ClassNotFoundException ex) {
                } catch (InstantiationException ex) {
                } catch (IllegalAccessException ex) {
                } catch (UnsupportedLookAndFeelException ex) {
                }

                JButton btn = new JButton("Testing");
                btn.addActionListener(new ActionHandler());

                JFrame frame = new JFrame("Test");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setLayout(new GridBagLayout());
                frame.add(btn);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        });
    }

    public class ActionHandler implements ActionListener {

        private Timer timer;
        private int count;
        private ActionEvent lastEvent;

        public ActionHandler() {
            timer = new Timer(250, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Tick " + count);
                    if (count == 2) {
                        doubleActionPerformed();
                    }
                    count = 0;
                }
            });
            timer.setRepeats(false);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (lastEvent != null && lastEvent.getSource() != e.getSource()) {
                System.out.println("Reset");
                count = 0;
            }
            lastEvent = e;
            ((JButton)e.getSource()).setText("Testing");
            count++;
            System.out.println(count);
            timer.restart();
        }

        protected void doubleActionPerformed() {
            Object source = lastEvent.getSource();
            if (source instanceof JButton) {
                ((JButton)source).setText("Double tapped");
            }
        }


    }

}

