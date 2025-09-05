package com.shubhgupta.practise.mainfiles;

import com.shubhgupta.practise.threadfiles.CountCallable;
import com.shubhgupta.practise.threadfiles.CountRunnable;

import static com.shubhgupta.practise.service.PracUtils.lineChange;
import static com.shubhgupta.practise.service.PracUtils.localPrint;

public class ThreadLifeCycleDemo {
    public static void main(String[] args) throws InterruptedException {

        CountCallable countCallable = new CountCallable();
        CountRunnable countRunnable = new CountRunnable();
        Thread t = new Thread(() -> {
            lineChange();
        localPrint("Thread is running...");
            try {
                Thread.sleep(1000); // Timed Waiting
                synchronized (ThreadLifeCycleDemo.class) {
                    ThreadLifeCycleDemo.class.wait(); // Waiting
                }
                lineChange();
                localPrint("total From CountCallable");
                localPrint(countCallable.call());
                countRunnable.run();
            } catch (Exception e) {
                e.printStackTrace();
            }
            lineChange();
        localPrint("Thread finished execution.");
        });

        lineChange();
        localPrint("Thread state after creation: " + t.getState()); // NEW

        t.start();
        lineChange();
        localPrint("Thread state after start: " + t.getState()); // RUNNABLE

        t.sleep(100);
        lineChange();
        localPrint("Thread state while running: " + t.getState()); // RUNNING or TIMED_WAITING

        t.sleep(2000);
        lineChange();
        localPrint("Thread state after sleep: " + t.getState()); // WAITING

        synchronized (ThreadLifeCycleDemo.class) {
            ThreadLifeCycleDemo.class.notifyAll(); // Move from WAITING -> RUNNABLE
        }

        t.join(); // Wait for thread to finish
        lineChange();
        localPrint("Thread state after termination: " + t.getState()); // TERMINATED


    }
}
