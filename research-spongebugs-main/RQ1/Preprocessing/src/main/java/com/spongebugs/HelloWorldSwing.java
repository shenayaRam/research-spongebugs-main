package com.sorald;


import javax.swing.JFrame;

public class HelloWorldSwing {

    public static void main(String[] args) {
        HelloWorldSwing helloWorldSwing = new HelloWorldSwing();
        helloWorldSwing.execute();
    }

    private void execute() {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new SignUpScreen();;
            }
        });
    }

    private class SignUpScreen extends JFrame {
        private static final long serialVersionUID = 1L;

        SignUpScreen() {
            super("No Layout Manager");
            setLayout(null);
//          setTitle("Login");
            setTitle("Sign Up");
//          setSize(300, 300);
            setSize(500, 1500);
            show();
        }
    }
}

