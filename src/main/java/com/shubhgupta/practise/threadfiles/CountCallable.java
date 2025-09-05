package com.shubhgupta.practise.threadfiles;

import java.util.concurrent.Callable;

public class CountCallable implements Callable<Integer> {
    public Integer call() {
        int total = 0;
        for (int i = 1; i <= 10; i++) {
            total += i; // Adds up the numbers
        }
        return total; // Returns the sum, which is 55
    }
}
