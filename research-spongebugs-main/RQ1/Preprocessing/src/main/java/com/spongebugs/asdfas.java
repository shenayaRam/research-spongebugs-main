package com.sorald;


import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class asdfas extends JFrame {


public static void main(String[] args) {
    asdfas ex = new asdfas();
    ex.setVisible(true);
}

public asdfas() {
    init();
}

private void init() {
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    this.setBounds(100,100,200,200);

    final JButton button = new JButton("Show modal dialog");
    button.addActionListener( new ActionListener() {

        @Override
        public void actionPerformed(ActionEvent arg0) {
            Dialog d = new Dialog();
            d.setVisible(true);         

            button.setText(d.getDialogResult().value);
            revalidate();
            repaint();
        }
    });

    this.add(button);       
}
class DialogResult {
    public String value;
}
class Dialog extends JDialog {
    JTextField tf = new JTextField(20);
    private DialogResult result = new DialogResult();
    public Dialog() {
        super();
        init();
    }

    private void init() {
        this.setModal(true);

        this.setSize(new Dimension(100,100));
        JButton ok = new JButton("ok");
        ok.addActionListener( new ActionListener () {

            @Override
            public void actionPerformed(ActionEvent arg0) {
                result = new DialogResult();
                result.value = tf.getText();
                setVisible(false);
            }

        });
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.add(tf);
        p.add(ok);
        this.add(p);
    }

    public DialogResult getDialogResult() {
        return result;
    }
}
}

