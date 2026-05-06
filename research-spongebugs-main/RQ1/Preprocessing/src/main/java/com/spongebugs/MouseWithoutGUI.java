package com.sorald;
import java.awt.MouseInfo;

public class MouseWithoutGUI {  
    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println(MouseInfo.getPointerInfo());
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

