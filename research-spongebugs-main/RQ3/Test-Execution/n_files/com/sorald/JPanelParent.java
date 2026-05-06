package com.sorald;
import java.awt.Color;
import java.awt.HeadlessException;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class JPanelParent extends JFrame {

    public JPanelParent() throws HeadlessException {
        JPanel nPanel = getNode(10, 10, 20, 20, Color.red, 1);
        JPanel nPanel2 = getNode(20, 20, 20, 20, Color.yellow, 2);
        JPanel nPanel3 = getNode(30, 30, 20, 20, Color.green, 3);
        JLayeredPane pane = new JLayeredPane();
        pane.add(nPanel, new Integer(1));
        pane.add(nPanel2, new Integer(2));
        pane.add(nPanel3, new Integer(3));

        setContentPane(pane);
        getContentPane().setBackground(Color.BLACK);
    }

    public JPanel getNode(int i, int i1, int j, int j1, Color color, int zOrder) {
        JPanel nodePanel = new JPanel();
        nodePanel.setBackground(color);
        nodePanel.setBounds(i, i1, j, j1);
        nodePanel.setOpaque(true);
        nodePanel.setLayout(null);
        return nodePanel;
    }

    public static void main(String argv[]) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JPanelParent jpp = new JPanelParent();
                jpp.setVisible(true);
                jpp.setSize(300, 300);
                jpp.setBackground(Color.black);
            }
        });

    }
}

