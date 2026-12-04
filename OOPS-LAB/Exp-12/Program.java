Calculator.java
package com.studyopedia;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {
    String execute(String id, int time) throws RemoteException;
}


CalculatorImpl.java
package com.studyopedia;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator {
    
    public CalculatorImpl() throws RemoteException {
        super();
    }

    @Override
    public String execute(String id, int time) throws RemoteException {
        System.out.println(id + " started by " + Thread.currentThread().getName());
        try { 
            Thread.sleep(time);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(id + " completed");
        return id + " completed";
    }
}


Server.java
package com.studyopedia;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.ExportException;

public class Server {
    public static void main(String[] args) {
        try {
            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(1236);
            } catch (ExportException e) {
                registry = LocateRegistry.getRegistry(1236);
            }
            registry.rebind("TaskServer", new CalculatorImpl()); 
            System.out.println("RMI Server is ready...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}


Client.java
package com.studyopedia;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;
import java.util.concurrent.*;

public class Client {
    
    static Calculator getService() throws Exception {
        Registry r = LocateRegistry.getRegistry("localhost", 1236);
        return (Calculator) r.lookup("TaskServer");
    }

    static void run(Calculator c, int n, String[] ids, int[] times) throws Exception {
        ExecutorService ex = Executors.newFixedThreadPool(n);
        List<Future<String>> results = new ArrayList<>();
        long start = System.currentTimeMillis(); 
        
        for (int i = 0; i < n; i++) {
            final int j = i;
            results.add(ex.submit(() -> c.execute(ids[j], times[j])));
        }
        
        for (Future<String> f : results) {
            System.out.println(f.get());
        }
        
        System.out.println("Total Time: " + (System.currentTimeMillis() - start) + "ms");
        ex.shutdown();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("1. Normal Test");
            System.out.println("2. Single Client");
            System.out.println("3. No Clients");
            System.out.println("4. Large Load");
            System.out.println("5. Client Before Server");
            System.out.println("6. Rebind on Restart");
            System.out.println("7. Long Task");
            System.out.println("8. Same Client ID");
            System.out.println("9. Registry Port Already Bound");
            System.out.println("10. Mixed Task Durations");
            System.out.print("Enter Test Case: "); 
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                case 2:
                case 4:
                case 7: {
                    System.out.print("Enter number of clients: ");
                    int n = sc.nextInt();
                    System.out.print("Enter task time (ms): ");
                    int time = sc.nextInt();
                    String[] ids = new String[n];
                    int[] times = new int[n];
                    for (int i = 0; i < n; i++) {
                        ids[i] = "Client-" + (i + 1);
                        times[i] = time;
                    }
                    run(getService(), n, ids, times);
                    break;
                }
                case 3:
                    System.out.println("Server is idle. No clients.");
                    break;
                case 5:
                    System.out.println("Stop the server before this test."); 
                    try {
                        getService();
                        System.out.println("Server is running. Stop it and try again.");
                    } catch (Exception e) {
                        System.out.println("Client connection failed as expected.");
                    }
                    break;
                case 6:
                    System.out.println("Restart the server first.");
                    System.out.println("Server startup uses rebind to register the new object.");
                    System.out.println(getService().execute("Restart-Test", 100));
                    break;
                case 8: {
                    System.out.print("Enter number of clients: ");
                    int n = sc.nextInt();
                    System.out.print("Enter task time (ms): ");
                    int time = sc.nextInt();
                    String[] ids = new String[n];
                    int[] times = new int[n];
                    Arrays.fill(ids, "Client-A");
                    Arrays.fill(times, time);
                    run(getService(), n, ids, times);
                    break; 
                }
                case 9:
                    try {
                        LocateRegistry.createRegistry(1236); // Matching your port configuration
                        System.out.println("Registry created.");
                    } catch (Exception e) {
                        System.out.println("Registry port is already bound.");
                    }
                    break;
                case 10: {
                    System.out.print("Enter number of clients: ");
                    int n = sc.nextInt();
                    String[] ids = new String[n];
                    int[] times = new int[n];
                    for (int i = 0; i < n; i++) {
                        ids[i] = "Client-" + (i + 1);
                        System.out.print("Enter task time for " + ids[i] + ": ");
                        times[i] = sc.nextInt();
                    }
                    run(getService(), n, ids, times);
                    break;
                }
                default:
                    System.out.println("Invalid test case."); 
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("*****************************");
            System.out.println("Name   : YUGASHREE R");
            System.out.println("Reg No : 2117250020530");
            System.out.println("****************************");
            sc.close();
        }
    }
}
