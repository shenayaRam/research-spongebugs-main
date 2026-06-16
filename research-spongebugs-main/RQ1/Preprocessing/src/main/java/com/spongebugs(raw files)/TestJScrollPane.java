//
//  Test ScrollPane with very very long string
//
package com.sorald;

import javax.swing.*;

public class TestJScrollPane extends JFrame
{
    public TestJScrollPane()
    {
        //Create a long long string
        String s = "";
        int n = 0;
        for (int i=0; i<10000; i++)
        {
            s += Integer.toString(i)+"  ";

            //this next part breaks the string up into lots of lines
            //if commentted out, the whole string will appear on 1 line
            //with no vertical scrollbar
//            n++;
//            if(n==100)
//            {
//                s += "\n";
//                n = 0;
//            }
        }

        this.setDefaultCloseOperation((JFrame.EXIT_ON_CLOSE));
        this.setSize(400, 400);

        JTextArea area = new JTextArea(s);
        JScrollPane scrollpane = new JScrollPane(area);
        this.add(scrollpane);

        this.setVisible(true);
    }

    public static void main(String[] args)
    {
        TestJScrollPane myFrame = new TestJScrollPane();
    }

}

