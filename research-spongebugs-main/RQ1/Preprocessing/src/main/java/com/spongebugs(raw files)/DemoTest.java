package com.sorald;
import java.awt.BorderLayout;
import javax.swing.*;
public class DemoTest {

    JFrame frame = new JFrame();
    JLabel lbl1 = new JLabel();
    JLabel lbl2 = new JLabel();
    SwingWorker<Void,Void> worker1 = new SwingWorker<Void,Void>()
    {

        @Override
        protected Void doInBackground() throws Exception {

            for(int i = 0;i<=100;i++)
            {
                lbl1.setText("Counter1 Value:"+Integer.toString(i));
                try
                {
                    Thread.sleep(100);
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
            return null;
        }

        @Override
        protected void done()
        {
            lbl1.setText("Thread 1 completed its job");
            worker2.execute();
        }
    };
    SwingWorker<Void,Void> worker2 = new SwingWorker<Void,Void>()
    {

        @Override
        protected Void doInBackground() throws Exception {

            for(int i = 0;i<=100;i++)
            {
                lbl2.setText("Counter1 Value:"+Integer.toString(i));
                try
                {
                    Thread.sleep(100);
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
            return null;
        }

        @Override
        protected void done()
        {
            lbl2.setText("Thread 2 completed its job");

        }
    };
    public DemoTest()
    {
        frame.setSize(400,400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(lbl1,BorderLayout.NORTH);
        frame.add(lbl2,BorderLayout.SOUTH);
        frame.setVisible(true);
        try
        {
            worker1.execute();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        //close dialog box
    }
    public static void main(String []args)
    {
        DemoTest d = new DemoTest();
    }

}

