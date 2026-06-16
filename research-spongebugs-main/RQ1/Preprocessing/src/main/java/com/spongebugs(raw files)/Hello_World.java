package com.sorald;


import javax.swing.*;

public class Hello_World extends JFrame {

    public static void main(String[] args) {
        JFrame frame = new Hello_World();
        frame.setSize( 300, 200 );
        frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        frame.setTitle( "Hello world" );
        frame.setVisible( true );
    }
}

