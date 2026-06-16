package com.sorald;
import java.io.IOException;
import java.net.Socket;

public class PortDetect {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("1.2.3.4", 8080);
            System.out.println("alive");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("dead");
        }
    }
}