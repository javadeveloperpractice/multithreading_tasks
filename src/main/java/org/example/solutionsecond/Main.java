package org.example.solutionsecond;

public class Main {
    //Task 2 — Producer–Consumer with wait/notify

    static class SimpleQueue {
        private final int[] buffer = new int[5];

        private int size = 0;
        private int head = 0;
        private int tail = 0;


        public synchronized void produce(int value) throws InterruptedException {
            while(size == buffer.length) {
                wait();
            }

            buffer[tail] = value;
            tail = (tail + 1) % buffer.length;
            size++;

            notifyAll();
        }

        public synchronized int consume() throws InterruptedException {
            while(size ==0) {
                wait();
            }

            int value = buffer[head];
            head = (head + 1) % buffer.length;
            size--;

            notifyAll();

            return value;
        }
    }

    //Problem: Two threads share a fixed-size buffer.
    // The producer adds numbers 1..20. The consumer reads and prints them. Use wait() / notify() so:
    //        - Producer blocks when the buffer is full
    //        - Consumer blocks when the buffer is empty

    public static void main(String[] args) {

        SimpleQueue simpleQueue = new SimpleQueue();

        Thread producer = new Thread(() -> {
            try {
                for(int i = 1; i <= 20; i++) {
                    simpleQueue.produce(i);
                    System.out.println("Produced: " + i);
                }
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 20; i++) {
                    System.out.println("Consumed: " + simpleQueue.consume());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

    }
}
