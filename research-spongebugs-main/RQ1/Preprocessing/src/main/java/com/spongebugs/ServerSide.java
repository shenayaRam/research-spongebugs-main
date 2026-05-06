package com.sorald;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;

public class ServerSide {

public static void main(String[] args) {
    try {
        ServerSocket ss = new ServerSocket(1234);
        System.out.println("waiting for connection...");
        DataInputStream dis = new DataInputStream(ss.accept().getInputStream());
        System.out.println("Successfully Connected\n" + dis.readUTF());
    } catch (IOException ex) {
        System.out.println("Server Not Started : " + ex);
    }
}
}

