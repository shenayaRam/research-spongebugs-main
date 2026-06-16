package com.sorald;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;

public class SliderMappingTest
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(new Runnable()
        {
            @Override
            public void run()
            {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI()
    {
        JFrame f = new JFrame();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        final JButton startButton = new JButton("Start");
        final JSlider progressSlider = new JSlider(0, 1000, 0);

        startButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                startButton.setEnabled(false);
                SliderMappingDummyAudioClip audioClip = 
                    new SliderMappingDummyAudioClip();
                SliderMappingDummyPlayer player = 
                    new SliderMappingDummyPlayer(progressSlider, audioClip);
                player.start();
            }
        });


        f.getContentPane().setLayout(new GridLayout());
        f.getContentPane().add(startButton);
        f.getContentPane().add(progressSlider);

        f.pack();
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

class SliderMappingDummyAudioClip
{
    private long startMicros;

    void start()
    {
        startMicros = System.nanoTime() / 1000L;
    }

    long getMicrosecondLength()
    {
        // 10 seconds
        return 10L * 1000L * 1000L;
    }

    long getMicrosecondPosition()
    {
        return (System.nanoTime() / 1000L) - startMicros;
    }

    public boolean isRunning()
    {
        return getMicrosecondPosition() <= getMicrosecondLength();
    }

}

class SliderMappingDummyPlayer
{
    private final SliderMappingDummyAudioClip audioClip;
    private final JSlider slider;

    SliderMappingDummyPlayer(
        JSlider slider, 
        SliderMappingDummyAudioClip audioClip)
    {
        this.slider = slider;
        this.audioClip = audioClip;
    }

    void start()
    {
        Thread t = new Thread(new Runnable()
        {
            @Override
            public void run()
            {
                doRun();
            }
        });
        t.setDaemon(true);
        t.start();
    }

    private void doRun()
    {
        audioClip.start();
        while (audioClip.isRunning()) 
        {
            updateSlider();
            try 
            {
                Thread.sleep(30);
            }
            catch (InterruptedException ex) 
            {
                Thread.currentThread().interrupt();
                return;
            }
        }        
    }

    private void updateSlider()
    {
        long currentMicros = audioClip.getMicrosecondPosition();

        // Compute the progress as a value between 0.0 and 1.0
        double progress = 
            (double)currentMicros / audioClip.getMicrosecondLength();

        // Compute the slider value to indicate the progress
        final int sliderValue = (int)(progress * slider.getMaximum());

        System.out.println("update "+progress);

        // Update the slider with the new value, on the Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable()
        {
            @Override
            public void run()
            {
                slider.setValue(sliderValue);
            }
        });
    }

}

