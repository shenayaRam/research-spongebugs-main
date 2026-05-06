package com.sorald;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class MaximizedFrame
{
  private static final int MAX_WIDTH = 1024;
  private static final int MAX_HEIGHT = 768;

  public MaximizedFrame()
  {
    JFrame frame = new JFrame("Maximized Frame");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    Dimension frameSize = screenSize;

    if (screenSize.width > MAX_WIDTH || screenSize.height > MAX_HEIGHT)
    {
      frameSize = new Dimension(MAX_WIDTH, MAX_HEIGHT);
    }

    frame.setPreferredSize(frameSize);
    frame.setMinimumSize(frameSize);
    frame.setMaximumSize(frameSize);

    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
  }

  public static void main(String[] args)
  {
    SwingUtilities.invokeLater(new Runnable()
    {
      @Override
      public void run()
      {
        new MaximizedFrame();
      }
    });
  }
}

