package com.sorald;


import java.awt.EventQueue;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class GridBagBankingApp extends JFrame {

    public GridBagBankingApp() {

        initUI();

        setTitle("MES Banking App");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void initUI() {

        JLabel titlelabel = new JLabel("Verification Page");
        JLabel namelabel = new JLabel("Name: ");
        JTextField namefield = new JTextField(10);
        JLabel birthdaylabel = new JLabel("Birth date: ");
        JLabel dayDD = new JLabel("Day:");
        String[] daysArray = new String[]{"1", "2", "3", "4", "5", 
            "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", 
            "16", "17", "18"};// 31
        JComboBox BDday = new JComboBox(daysArray);
        JLabel monthDD = new JLabel("Month:");
        String[] monthsArray = new String[]{"1", "2", "3", "4", "5", 
            "6", "7", "8", "9", "10", "11", "12"}; // 12 months
        JComboBox BDmonth = new JComboBox(monthsArray);

        //title section
        setLayout(new GridBagLayout());
        GridBagConstraints grid = new GridBagConstraints();
        grid.fill = GridBagConstraints.CENTER;
        grid.insets = new Insets(5, 5, 5, 5);   
        grid.gridwidth = 5;
        add(titlelabel, grid);

        //name section
        grid.fill = GridBagConstraints.HORIZONTAL;
        grid.gridwidth = 1;
        grid.gridy = 1;
        add(namelabel, grid);

        grid.gridx = 1;
        grid.gridwidth = 4;
        add(namefield, grid); 

        //birthday section
        grid.gridx = 0;
        grid.gridy = 2;
        grid.gridwidth = 1;
        add(birthdaylabel, grid); 

        grid.gridx = 1;
        add(dayDD, grid); 

        grid.gridx = 2;
        add(BDday, grid);

        grid.gridx = 3;
        add(monthDD, grid);

        grid.gridx = 4;
        add(BDmonth, grid);

        pack();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                GridBagBankingApp ex = new GridBagBankingApp();
                ex.setVisible(true);
            }
        });
    }
}

