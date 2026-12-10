package com.smartcampus.util;

public class MultithreadingDemo {

    public static void runDemo() {

        AttendanceCounter counter = new AttendanceCounter();

        Thread t1 = new Thread() {
            @Override
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    counter.increment();

                    System.out.println(
                        Thread.currentThread().getName() + " : Student Task: " + i
                    );

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        };

        Runnable task = new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    counter.increment();

                    System.out.println(
                        Thread.currentThread().getName() + " : Event Task: " + i
                    );

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        };

        Thread t2 = new Thread(task);

        t1.setName("Student-Thread");
        t2.setName("Event-Thread");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Thread 1: " + t1.getName());
        System.out.println("Thread 2: " + t2.getName());

        System.out.println("Thread 1 Priority: " + t1.getPriority());
        System.out.println("Thread 2 Priority: " + t2.getPriority());

        t1.start();
        t2.start();

        System.out.println("Student Thread Alive: " + t1.isAlive());
        System.out.println("Event Thread Alive: " + t2.isAlive());

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(e);
        }

        System.out.println("Student Thread Alive: " + t1.isAlive());
        System.out.println("Event Thread Alive: " + t2.isAlive());

        System.out.println("Total Tasks Completed: " + counter.getCount());

        System.out.println("Both tasks completed.");
    }

    static class AttendanceCounter {
        private int count = 0;

        synchronized void increment() {
            count++;
        }

        synchronized int getCount() {
            return count;
        }
    }
}