package com.sorald;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientSide {

    public static void main(String[] args) {
        try (Socket s = new Socket("localhost", 1234);
             DataOutputStream dos = new DataOutputStream(s.getOutputStream())) {
            dos.writeUTF("Hello");
        } catch (IOException ex) {
            System.out.println("Connection failed");
        }
    }
}