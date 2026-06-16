package com.sorald;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultithreadedServer {

    public static final int PORT = 10000;

    public static void main(String[] args) {
        try(ServerSocket server = new ServerSocket(PORT)) {
            ExecutorService executorService = Executors.newFixedThreadPool(5); // Use a fixed thread pool for better performance
            while (true) {
                Socket connection = server.accept();
                Thread client = new ClientThread(connection, executorService);
                client.start();
            }
        } catch (IOException ex) {
            System.out.println("Error start server");
        }
    }

}

class ClientThread extends Thread {
    private final ServerSocket server;
    private final ExecutorService executorService;

    public ClientThread(Socket connection, ExecutorService executorService) {
        this.server = connection;
        this.executorService = executorService;
    }

    @Override
    public void run() {
        try {
            // Do communication with client using executor service
            executorService.submit(() -> {
                processConnection(connection);
            });
        } catch (IOException ex) {
            System.out.println("Error processing connection");
        }
    }

    private void processConnection(Socket connection) throws IOException {
        // Simulate receiving data from the client and sending a response
        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = connection.getInputStream().read(buffer)) != -1) {
            String message = new String(buffer, 0, bytesRead);
            System.out.println("Received: " + message);
            // Send a response back to the client
            String response = "Hello from server!";
            byte[] responseBytes = response.getBytes();
            connection.getOutputStream().write(responseBytes);
        }
    }

}