package com.sorald;
import java.util.*;
import java.io.*;
import java.net.*;
class TCPServer {
    public static void main(String args[]) throws Exception {
        ServerSocket server = new ServerSocket(4888);
        while (true) {
            Socket client = server.accept();
            System.out.println(client);
            DataOutputStream out = new DataOutputStream(client.getOutputStream());
            File path = new File("C://Users/Brian/Desktop");
            String[] files = path.list();
            String send = "";
            for (String file : files) {
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) { // Use try-with-resources
                    send += reader.readLine() + "\n";
                }
            }
            send += "END\n"; // Add SOMETHING LIKE THIS -------------------------
            out.writeBytes(send);
        }
    }
}