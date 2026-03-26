package com.gla.Interface.FunctionalInterfaces.backgroundjobs;
public class BackgroundJobTest {
    public static void main(String[] args) {
        Runnable task1 = () -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Task 1 - Step " + i);
                try { Thread.sleep(500); } catch (InterruptedException e) {}
            }
        };
        Runnable task2 = () -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Task 2 - Step " + i);
                try { Thread.sleep(500); } catch (InterruptedException e) {}
            }
        };
        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);

        thread1.start();
        thread2.start();
    }
}