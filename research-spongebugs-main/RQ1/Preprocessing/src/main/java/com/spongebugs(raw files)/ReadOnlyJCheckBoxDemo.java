package com.sorald;
import java.awt.*;
import javax.swing.*;
import javax.swing.JToggleButton.*;

public class ReadOnlyJCheckBoxDemo implements Runnable
{
  public static void main(String[] args)
  {
    SwingUtilities.invokeLater(new ReadOnlyJCheckBoxDemo());
  }

  public void run()
  {
    JCheckBox choice1 = new JCheckBox("Red");
    choice1.setModel(new ReadOnlyToggleButtonModel(true));
    choice1.setFocusable(false);

    JCheckBox choice2 = new JCheckBox("Green");
    choice2.setModel(new ReadOnlyToggleButtonModel(false));
    choice2.setFocusable(false);

    JPanel buttonPanel = new JPanel(new GridLayout(2,1));
    buttonPanel.add(choice1);
    buttonPanel.add(choice2);

    JFrame f = new JFrame();
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.add(buttonPanel);
    f.pack();
    f.setLocationRelativeTo(null);
    f.setVisible(true);
  }

  public class ReadOnlyToggleButtonModel extends ToggleButtonModel
  {
    public ReadOnlyToggleButtonModel()
    {
      super();
    }

    public ReadOnlyToggleButtonModel(boolean selected)
    {
      super();
      super.setSelected(selected);
    }

    @Override
    public void setSelected(boolean b)
    {
      // intentionally do nothing
    }
  }
}

