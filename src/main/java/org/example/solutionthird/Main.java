package org.example.solutionthird;

public class Main {

    // Task 3 — Print "A1 B2 C3 D4…" with thread coordination
    // Thread 1 (letter): A B C D E F G H I J
    // Thread 2 (number): 1 2 3 4 5 6 7 8 9 10

    // Problem: Two threads must print alternating output: A1 B2 C3 D4 ... J10.
    // Thread 1 prints one letter, then Thread 2 prints one number, repeat.

    private boolean letterTurn = true;

    public synchronized void printLetter(char c) {
        try {
            while (!letterTurn) {
                wait();
            }

            System.out.print(c);

            letterTurn = false;
            notifyAll();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void printNumber(int number) {
        try {
            while (letterTurn) {
                wait();
            }

            System.out.print(number + " ");

            letterTurn = true;
            notifyAll();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Main printer = new Main();

        Thread letters = new Thread(() -> {
            for (char c = 'A'; c <= 'J'; c++){
                printer.printLetter(c);
            }
        });

        Thread numbers = new Thread(() -> {
            for(int i = 1; i <= 10; i++) {
                printer.printNumber(i);
            }
        });

        letters.start();
        numbers.start();

        letters.join();
        numbers.join();
    }
}
