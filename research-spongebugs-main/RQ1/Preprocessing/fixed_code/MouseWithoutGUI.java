package com.sorald;
import java.awt.MouseInfo;

public class MouseWithoutGUI {  
    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println(MouseInfo.getPointerInfo());
            try {
                Thread.sleep(10);
// Either re-interrupt this method or rethrow the "InterruptedException" that can be caught here. (BUG, major)
            } catch (InterruptedException e) {
                // Handle the exception appropriately if needed
                e.printStackTrace();
            }
        }
    }
}