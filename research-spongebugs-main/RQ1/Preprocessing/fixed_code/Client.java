package com.sorald;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class Client {
    private Socket socket; // Use a try-with-resources or close this "Socket" in a "finally" clause. (BUG, critical)

    public Client() throws IOException {
        try {
            socket = new Socket("localhost", 2222);

            // InputStream in = socket.getInputStream();
            while (true) {
                System.out.println("Socket - " + socket.getLocalPort());
                OutputStream os = socket.getOutputStream();
                InputStream is = socket.getInputStream();
                PrintWriter pw = new PrintWriter(os, true);

                try {
                    pw.println("Hi Server");
                    Thread.sleep(2000);
                    System.out.println(br.readLine());
                    System.out.println("Got reply from server..");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    System.out.println("Client Constructor Exception");
                }
            }
        } catch (IOException/* | /*InterruptedException*/ e) {
            e.printStackTrace();
            System.out.println("Client Constructor Exception");
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        Client client = new Client();
    }
}