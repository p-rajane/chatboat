package org.project;

import java.io.*;
import java.net.*;

public class TCPClient {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 12345;
    public static void main(String[] args) {
        int COUNTER = 0;
        System.out.println("Connecting to server...");
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
             BufferedReader in = new BufferedReader(new
                     InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader keyboardInput = new BufferedReader(new
                     InputStreamReader(System.in))) {
            System.out.println("Connected to the server!");
            String clientMessage;
            String serverResponse;
            while (true) {
                System.out.print("Send message to server): ");
                //Read message from server
                if( COUNTER == 2) {
                    Socket clientSocket = new Socket("localhost", 12345);
                    clientSocket.close();
                    System.exit(1);// Client closes its socket
                } else {
                    clientMessage = keyboardInput.readLine();
                    out.println("Client: " + clientMessage);
                    if (clientMessage.equalsIgnoreCase("exit")) {
                        in.close();
                        break;
                    }
                    // Read response from server
                    if ((serverResponse = in.readLine()) != null) {
                        System.out.println(serverResponse);
                        if (serverResponse.toLowerCase().contains("server: exit")) { // Check for server's exit message
                            break;
                        }
                        COUNTER++;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Disconnected from server.");
        }
    }
}