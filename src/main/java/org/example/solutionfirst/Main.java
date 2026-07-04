package org.example.solutionfirst;

public class Main {

    static class Counter {
        private int count = 0;

        synchronized void increment() { count++; }
        int getCount()   { return count; }
    }

    public static void main(String[] args) throws InterruptedException {

        //Task 1 — Thread‑Safe Counter (synchronized / AtomicInteger)

        Counter counter = new Counter();

        Thread[] threads = new Thread[10];

        for(int i = 0; i < threads.length; i++) {
            threads[i] = new Thread (() -> {
                for(int j = 1; j <= 1000; j++){
                    counter.increment();
                }
            });
            threads[i].start();
        }

        for(Thread thread : threads){
            thread.join();
        }

        System.out.println(counter.getCount());

        // Problem: count++ is not atomic.
        // Write a program that starts 10 threads, each calling increment() 1000 times.
        // Fix the Counter so the final result is always exactly 10 000.
    }
}
