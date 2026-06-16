package com.sorald;


import java.util.Random;
import javax.swing.JButton;

public class SelectRandomBtn {

    public static String text2 = "text2";

    public static void randomButton(JButton button1, JButton button2,
            JButton button3) {
        String text = "text";
        boolean isFound = true;
        JButton[] arr = { button1, button2, button3 };
        Random r = new Random();
        for (int i = 0, length = arr.length; i < length; i ++) {
            if (arr[i].getText().isEmpty()) {
                isFound = false;
            }
        }
        do {
            JButton b = arr[r.nextInt(arr.length)];
            if (b.getText().isEmpty()) {
                isFound = true;
                System.out.println("Button Name ::: " + b.getName());
                System.out.println("Button text before replace  ::: "
                        + b.getText());
                b.setText(text);
                System.out.println("Button text after replace  ::: "
                        + b.getText());
                b.setEnabled(false);
            }
        } while (!isFound);
    }

    public static void main(String[] args) {
        JButton button1 = new JButton("Empty");
        button1.setName("button1");
        JButton button2 = new JButton();
        button2.setName("button2");
        JButton button3 = new JButton();
        button3.setName("button3");

        randomButton(button1, button2, button3);
    }
}

