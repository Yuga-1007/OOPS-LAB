Server.java
package com.studyopedia;

import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
        int port = 5067;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server Started Successfully");
            System.out.println("Waiting for Clients...");
            
            // Accept multiple clients
            while (true) {
                try (Socket socket = serverSocket.accept();
                     BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                     PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {
                     
                    System.out.println("\nServer: Client Connected Successfully");
                    String message = input.readLine();
                    
                    if (message == null) {
                        System.out.println("Client disconnected.");
                        continue;
                    }
                    if (message.isEmpty()) {
                        System.out.println("Received: (blank)");
                    } else {
                        System.out.println("Received: " + message);
                    }
                    
                    // Send reply to client
                    output.println("Welcome Client");
                    System.out.println("Reply sent: Welcome Client");
                    System.out.println("Server: Connection Closed");
                } catch (IOException e) {
                    System.out.println("Client communication error: " + e.getMessage());
                }
            }
        } catch (BindException e) {
            System.out.println("Error: Port " + port + " is already in use.");
        } catch (IOException e) {
            System.out.println("Server Error: " + e.getMessage());
        }
        
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name: YUGASHREE R");
        System.out.println("Reg.No: 2117250020530");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~");
    }
}





Client.java
package com.studyopedia;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int port = 5067;
        
        try (Socket socket = new Socket(host, port);
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             Scanner sc = new Scanner(System.in)) {
             
            System.out.println("Client: Connected Successfully");
            System.out.print("Enter message: ");
            String message = sc.nextLine();
            
            // Send message to server
            output.println(message);
            
            // Receive server reply
            String reply = input.readLine();
            System.out.println("Server Reply: " + reply);
            System.out.println("Client: Socket Closed");
            
        } catch (UnknownHostException e) {
            System.out.println("Error: Unknown host name.");
        } catch (ConnectException e) {
            System.out.println("Unable to connect to the server.");
        } catch (IOException e) {
            System.out.println("Client Error: " + e.getMessage());
        }
        
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name: YUGASHREE R");
        System.out.println("Reg.No: 2117250020530");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~");
    }
}
