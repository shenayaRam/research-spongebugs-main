package com.sorald;

import java.awt.Component;
import java.util.HashMap;
import java.util.Map.Entry;
import javax.swing.JButton;
import javax.swing.JComponent;

public class HashMapToResetBooleans 
{
  static HashMap<JComponent, Boolean> defaultVisibility;

  public     HashMapToResetBooleans() 
  {
    HashMapToResetBooleans           .defaultVisibility = new HashMap<>(9);
  }

  public static void setDefaultVisibility(JComponent j, boolean v) 
  {
    defaultVisibility.put(j, v);

    for(Component c : j.getComponents()) 
    {
       setDefaultVisibility((JComponent) c, v);
    }
  }  

  public static void setToDefaultVisibility() 
  {
    for(Entry <JComponent, Boolean> j : defaultVisibility.entrySet()) 
    {
      j.getKey().setVisible(j.getValue());
    }
  }  

  public static void main(String[] args) 
  {
    new HashMapToResetBooleans();

    JButton foo = new JButton("Foo");
    JButton bar = new JButton("Bar");

    setDefaultVisibility(foo, false);
    setDefaultVisibility(bar, true); 

    // ... later on ...
    foo.setVisible(true);
    bar.setVisible(false);

    // ... later yet ...
    setToDefaultVisibility();

    System.out.println(foo.isVisible());
    System.out.println(bar.isVisible()); 
  }
}

