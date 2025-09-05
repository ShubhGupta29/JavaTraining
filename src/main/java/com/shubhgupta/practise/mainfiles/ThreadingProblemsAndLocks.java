package com.shubhgupta.practise.mainfiles;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.IntStream;

public class ThreadingProblemsAndLocks {

    // --------------------------
    // 1. DEADLOCK DEMO
    // --------------------------
    static class DeadlockExample {
        private final Object lock1 = new Object();
        private final Object lock2 = new Object();

        public void task1() {
            synchronized (lock1) {
                System.out.println("Task1 got lock1");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (lock2) {
                    System.out.println("Task1 got lock2");
                }
            }
        }

        public void task2() {
            synchronized (lock2) {
                System.out.println("Task2 got lock2");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (lock1) {
                    System.out.println("Task2 got lock1");
                }
            }
        }

        // FIX: Avoid deadlock using lock ordering or tryLock with timeout
        private final ReentrantLock rlock1 = new ReentrantLock();
        private final ReentrantLock rlock2 = new ReentrantLock();

        public void safeTask() {
            try {
                if (rlock1.tryLock(200, TimeUnit.MILLISECONDS)) {
                    try {
                        if (rlock2.tryLock(200, TimeUnit.MILLISECONDS)) {
                            try {
                                System.out.println(Thread.currentThread().getName() + " got both locks safely");
                            } finally { rlock2.unlock(); }
                        }
                    } finally { rlock1.unlock(); }
                } else {
                    System.out.println(Thread.currentThread().getName() + " backing off to avoid deadlock");
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }

    // --------------------------
    // 2. STARVATION DEMO
    // --------------------------
    static class StarvationExample {
        private final ReentrantLock unfairLock = new ReentrantLock();
        private final ReentrantLock fairLock = new ReentrantLock(true);

        public void unfairTask() {
            try {
                unfairLock.lock();
                System.out.println(Thread.currentThread().getName() + " got UNFAIR lock");
                Thread.sleep(200);
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            finally { unfairLock.unlock(); }
        }

        public void fairTask() {
            try {
                fairLock.lock();
                System.out.println(Thread.currentThread().getName() + " got FAIR lock");
                Thread.sleep(200);
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            finally { fairLock.unlock(); }
        }
    }

    // --------------------------
    // 3. LIVELOCK DEMO
    // --------------------------
    static class LivelockExample {
        private final Random random = new Random();
        private final ReentrantLock lock = new ReentrantLock();

        public void tryWork() {
            while (true) {
                if (lock.tryLock()) {
                    try {
                        System.out.println(Thread.currentThread().getName() + " made progress!");
                        break;
                    } finally { lock.unlock(); }
                } else {
                    System.out.println(Thread.currentThread().getName() + " politely backing off...");
                    try { Thread.sleep(random.nextInt(300)); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                }
            }
        }
    }

    // --------------------------
    // 4. RACE CONDITION DEMO
    // --------------------------
    static class RaceConditionExample {
        private int count = 0; // unsafe shared variable
        private final AtomicInteger atomicCount = new AtomicInteger(0);

        public void incrementUnsafe() {
            count++; // race condition
        }

        public synchronized void incrementSafeSync() {
            count++; // safe with synchronized
        }

        public void incrementSafeAtomic() {
            atomicCount.incrementAndGet(); // safe with atomic
        }

        public int getCount() { return count; }
        public int getAtomicCount() { return atomicCount.get(); }
    }

    // --------------------------
    // MAIN DRIVER
    // --------------------------
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(5);

        System.out.println("\n=== DEADLOCK DEMO ===");
        DeadlockExample dead = new DeadlockExample();
        pool.execute(dead::task1);
        pool.execute(dead::task2);
        Thread.sleep(1000);
        System.out.println("FIXED DEADLOCK:");
        pool.execute(dead::safeTask);
        pool.execute(dead::safeTask);

        Thread.sleep(2000);

        System.out.println("\n=== STARVATION DEMO ===");
        StarvationExample starve = new StarvationExample();
        for (int i = 0; i < 5; i++) {
            pool.execute(starve::unfairTask);
        }
        Thread.sleep(2000);
        System.out.println("FIXED STARVATION (FAIR LOCK):");
        for (int i = 0; i < 5; i++) {
            pool.execute(starve::fairTask);
        }

        Thread.sleep(2000);

        System.out.println("\n=== LIVELOCK DEMO ===");
        LivelockExample live = new LivelockExample();
        pool.execute(live::tryWork);
        pool.execute(live::tryWork);

        Thread.sleep(2000);

        System.out.println("\n=== RACE CONDITION DEMO ===");
        RaceConditionExample race = new RaceConditionExample();

        // UNSAFE
        IntStream.range(0, 1000).forEach(i -> pool.execute(race::incrementUnsafe));
        Thread.sleep(1000);
        System.out.println("Unsafe counter (expected 1000): " + race.getCount());

        // SAFE WITH SYNCHRONIZED
        IntStream.range(0, 1000).forEach(i -> pool.execute(race::incrementSafeSync));
        Thread.sleep(1000);
        System.out.println("Safe counter with synchronized: " + race.getCount());

        // SAFE WITH ATOMIC
        IntStream.range(0, 1000).forEach(i -> pool.execute(race::incrementSafeAtomic));
        Thread.sleep(1000);
        System.out.println("Safe counter with Atomic: " + race.getAtomicCount());

        pool.shutdown();
    }
}

//    Deadlock: Two threads waiting forever (then fixed using tryLock with timeout).
//
//    Starvation: One thread never gets the unfair lock (fixed with fair ReentrantLock(true)).
//
//    Livelock: Threads backing off endlessly until random backoff lets one proceed.
//
//    Race Condition: Broken counter with count++, then fixed with synchronized and AtomicInteger.

