package com.shubhgupta.practise.mainfiles;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {

    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<String> future = executor.submit(() -> {
            Thread.sleep(1000);
            return "Hello Future!";
        });

        System.out.println(future.get()); // Blocks until done
        executor.shutdown();
    }
}
