package org.example;

import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class DeamonWorker {

    private final Semaphore wakeUp = new Semaphore(0);
    private final Semaphore wakeDown = new Semaphore(0);

    Thread daemon = new Thread(() -> {
        try {
            while(true){
                wakeUp.acquire();
                System.out.println("ОТБОЙ");
                wakeDown.release();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    });

    public DeamonWorker(){
        daemon.setDaemon(true);
        daemon.start();
    }

    public void LoaderDeamon(Scanner console) throws InterruptedException {
        while (console.hasNextLine()) {
            String command = console.nextLine();

            if ("ПОДЪЕМ".equals(command)) {
                wakeUp.release();
                wakeDown.acquire();
            } else if ("shutdown".equals(command)) {
                return;
            }
        }
    }
}