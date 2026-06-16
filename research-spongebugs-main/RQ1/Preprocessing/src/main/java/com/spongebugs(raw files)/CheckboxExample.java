package com.sorald;
import javax.swing.JOptionPane;

public class CheckboxExample extends javax.swing.JFrame {

    private javax.swing.JCheckBox jCheckBox1;

    public CheckboxExample() {
        jCheckBox1 = new javax.swing.JCheckBox();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.FlowLayout());

        jCheckBox1.setText("CheckMe");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        getContentPane().add(jCheckBox1);

        pack();
    }

    // this will get called when the state of the checkbox changes
    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {
        if(jCheckBox1.isSelected()) {
            JOptionPane.showMessageDialog(this, "Checked", "Message", 
                                          JOptionPane.INFORMATION_MESSAGE);
        }
        else {
            JOptionPane.showMessageDialog(this, "Unchecked", "Message", 
                                          JOptionPane.INFORMATION_MESSAGE); 
        }            
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CheckboxExample().setVisible(true);
            }
        });
    }
}

