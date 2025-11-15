package com.volitelecode;

public class VolatileFlagExample {

    private static volatile boolean running = true ;

    public static void main(String[] args) throws InterruptedException {


        Thread worker = new Thread(() -> {
            System.out.println(" started");
            int counter = 0;
            while (running) {
int x = 0;
for(int i = 0; i < 1000; i++) {
    x++;
}

if(counter++ % 1000 == 0) {
    System.out.println("Worker working");
}
try {
    Thread.sleep(1);
} catch (InterruptedException e) {
    throw new RuntimeException(e);
}
                System.out.println("Worker ended");
            }
        });

worker.start();
Thread.sleep(1000);


Thread.sleep(1000);
        System.out.println("Main: request to stop worker");

        System.out.println("Main: request to stop worker");
running = false;

worker.join();
        System.out.println("finish");
    }



}

