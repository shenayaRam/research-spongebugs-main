package com.sorald;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.*;

public class GridBagExample extends JPanel {
   private static final int PREF_W = 600;
   private static final int PREF_H = PREF_W;

   public GridBagExample() {
      super(new BorderLayout());
      add(new GridBagUsingPanel(), BorderLayout.NORTH);
   }

   @Override
   public Dimension getPreferredSize() {
      return new Dimension(PREF_W, PREF_H);
   }

   private static void createAndShowGui() {
      JFrame frame = new JFrame("GridBagExample");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.getContentPane().add(new GridBagExample());
      frame.pack();
      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
   }

   public static void main(String[] args) {
      SwingUtilities.invokeLater(new Runnable() {
         public void run() {
            createAndShowGui();
         }
      });
   }
}

class GridBagUsingPanel extends JPanel {
   public static final int COLUMNS = 2;
   public static final int ROWS = 3;
   private static final int TF_COLS = 10;
   private static int inset = 5;
   private static final Insets INSETS = new Insets(inset, inset, inset, inset);
   private static final Insets EXTRA_INSETS = new Insets(inset, inset, inset, 8 * inset);
   private static final int EB_GAP = 10;

   public GridBagUsingPanel() {
      super(new GridBagLayout());
      setBorder(BorderFactory.createEmptyBorder(EB_GAP, EB_GAP, EB_GAP, EB_GAP));
      for (int r = 0; r < ROWS; r++) {
         for (int c = 0; c < COLUMNS; c++) {
            addComponent(r, c);
         }
      }
   }

   private void addComponent(int r, int c) {
      int count = 1 + r * COLUMNS + c;
      JLabel label = new JLabel("label " + count);
      JTextField textField = new JTextField("value " + count, TF_COLS);

      GridBagConstraints gbc = new GridBagConstraints();
      gbc.gridx = 2 * c;
      gbc.gridy = r;
      gbc.anchor = GridBagConstraints.WEST;
      gbc.fill = GridBagConstraints.BOTH;
      gbc.gridwidth = 1;
      gbc.gridheight = 1;
      gbc.insets = INSETS;
      gbc.weightx = 0.1;
      gbc.weighty = 1.0;
      add(label, gbc);

      gbc.gridx++;
      gbc.anchor = GridBagConstraints.EAST;
      gbc.fill = GridBagConstraints.HORIZONTAL;
      gbc.weightx = 1.0;
      if (c != COLUMNS - 1) {
         gbc.insets = EXTRA_INSETS;
      }
      add(textField, gbc);
   }

}

