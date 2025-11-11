package org.project;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
public class TCPServer {
    private static ServerSocket serverSocket;
    private static final int PORT = 12345;
    public static void main(String[] args) {
        System.out.println("Starting server...");
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Server listening on port " + PORT);
            while (true) {
                Socket clientSocket = serverSocket.accept(); // Accept client connection
                System.out.println("Client connected: " + clientSocket.getInetAddress());
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (serverSocket != null) {
                    serverSocket.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (Exception e)
            {
                System.out.println("Program terminated...");
            }
        }
    }
}
class ClientHandler implements Runnable {
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
        try {
            in = new BufferedReader(new
                    InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void run() {
        try {
            String clientMessage;
            String serverResponse;
            BufferedReader keyboardInput = new BufferedReader(new
                    InputStreamReader(System.in));
            while (true) {
                // Read message from client
                if ((clientMessage = in.readLine()) != null) {
                    System.out.println("Client: " + clientMessage);
                    if (clientMessage.equalsIgnoreCase("exit")) {
                        break; // Exit loop if client sends "exit"
                    }
                }
                // Send response to client
                System.out.print("Server (to client): ");
                serverResponse = keyboardInput.readLine();
                out.println("Server: " + serverResponse);
                if (serverResponse.equalsIgnoreCase("exit")) {
                    break; // Exit loop if server sends "exit"
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                System.out.println("Client disconnected: " + clientSocket.getInetAddress());
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
