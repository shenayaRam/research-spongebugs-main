package com.sorald;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;

public class AddLabel extends JFrame {

    private JPanel contentPane;
    private JTextField textField;
    JPanel panel_1;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AddLabel frame = new AddLabel();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public AddLabel() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

        JPanel panel = new JPanel();
        contentPane.add(panel, BorderLayout.NORTH);

        JLabel lblNoOfLabels = new JLabel("Enter no of labels");

        textField = new JTextField();
        textField.setColumns(10);

        JButton btnAdd = new JButton("Add");
        GroupLayout glPanel = new GroupLayout(panel);
        glPanel.setHorizontalGroup(
            glPanel.createParallelGroup(Alignment.LEADING)
                .addGroup(glPanel.createSequentialGroup()
                    .addComponent(lblNoOfLabels)
                    .addPreferredGap(ComponentPlacement.RELATED)
                    .addComponent(textField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addGap(32)
                    .addComponent(btnAdd)
                    .addContainerGap(157, Short.MAX_VALUE))
        );
        glPanel.setVerticalGroup(
            glPanel.createParallelGroup(Alignment.LEADING)
                .addGroup(Alignment.TRAILING, glPanel.createSequentialGroup()
                    .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(glPanel.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblNoOfLabels)
                        .addComponent(textField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAdd)))
        );
        panel.setLayout(glPanel);

        panel_1 = new JPanel();
        JScrollPane jsp = new JScrollPane(panel_1);
        jsp.setPreferredSize(new Dimension(getWidth(), 60));
        contentPane.add(jsp, BorderLayout.CENTER);

        GridBagLayout gblPanel = new GridBagLayout();
        gblPanel.columnWidths = new int[] {0, 0, 0, 0};
        gblPanel.rowHeights = new int[] {0, 0, 0, 0, 0, 0};
        gblPanel.columnWeights = new double[] {0.0, 0.0, 1.0, Double.MIN_VALUE};
        gblPanel.rowWeights = new double[] {0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};

        panel_1.setLayout(gblPanel);
        panel_1.setBackground(Color.white);

        btnAdd.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                if (!"".equals(textField.getText())) {
                    addlabels(Integer.parseInt(textField.getText()));
                }
                panel_1.revalidate();
            }
        });
        pack();
    }

    public void addlabels(int num) {
        for (int i = 0; i < num; i++) {
            panel_1.add(new JLabel("Label " + i), new GridBagConstraints(1, i, 1, 1,
                    1, 0, GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 0, 0), 0, 0));
        }
    }
}