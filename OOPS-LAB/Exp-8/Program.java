package com.studyopedia;

class Race implements Runnable {
    private static final Object lock = new Object();
    private static String winner = null;

    private final String name;
    private final long delay;

    Race(String name, long delay) {
        this.name = name;
        this.delay = delay;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(name + " : " + i);

            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                System.out.println("FINISHED");
                Thread.currentThread().interrupt();
                return;
            }
        }

        synchronized (lock) {
            if (winner == null) {
                winner = name;
                System.out.println(name + " Wins the Race!");
            }
        }
    }
}

public class yuga {
    public static void main(String[] args) throws InterruptedException {

        Thread runnerA = new Thread(new Race("Runner A", 200));
        Thread runnerB = new Thread(new Race("Runner B", 600));
        
        // Starting both threads together so they run concurrently
        runnerA.start();
        runnerB.start();
        
        // Waiting for both threads to finish
        runnerA.join();
        runnerB.join();
        
        Thread.sleep(1000);
        System.out.println("FINISHED");
        
        System.out.println("~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name   : YUGASHREE R");
        System.out.println("Reg.No : 2117250020530");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~");
    }
}
