package com.shubhgupta.practise.mainfiles;

import java.util.concurrent.*;

public class CompletableFutureExample {
    public static void main(String[] args) {
        CompletableFuture<String> cf = CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
            return "Hello CompletableFuture!"; // returning the value
        }).thenApply(str -> str.toUpperCase()); // operation to be done on returned value

        cf.thenAccept(System.out::println); // Non-blocking // final output
        cf.join(); // Waits for completion (if needed) // join with main thread
    }
}
