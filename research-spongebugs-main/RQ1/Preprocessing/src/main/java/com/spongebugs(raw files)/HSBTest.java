package com.sorald;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.util.Queue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * @see http://stackoverflow.com/a/24718561/230513
 */
public class HSBTest {

    private static final float greenHue = 2 / 6f;
    private static final float blueHue = 4 / 6f;

    private void display() {
        JFrame f = new JFrame("HSBTest");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Fader fader = new Fader(greenHue, blueHue);
        f.add(fader);
        f.pack();
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        fader.start();
    }

    private static class Fader extends JPanel implements ActionListener {

        private final float N = 32;
        private final Queue<Color> clut = new LinkedList<Color>();
        Timer t = new Timer(50, this);

        public Fader(float h1, float h2) {
            float d = (h2 - h1) / N;
            for (int i = 0; i < N; i++) {
                clut.add(Color.getHSBColor(h1 + d * i, 1, 1));
            }
            for (int i = 0; i < N; i++) {
                clut.add(Color.getHSBColor(h2 - d * i, 1, 1));
            }
        }

        private void start() {
            t.start();
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            this.setBackground(clut.peek());
            clut.add(clut.remove());
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(256, 128);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {

            @Override
            public void run() {
                new HSBTest().display();
            }
        });
    }
}

