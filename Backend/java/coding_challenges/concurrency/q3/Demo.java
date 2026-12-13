package concurrency.q3;


import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Demo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
//        System.out.println("Starting...");
//
//        int result = calculate();
//
//        System.out.println("Result: " + result);
//
//        System.out.println("Finished...");


//        CompletableFuture<String> future =
//                CompletableFuture
//                        .supplyAsync(() -> "hello")
//                        .thenApply(String::toUpperCase)
//                        .thenApply(result -> result + " WORLD");

        System.out.println("Starting...");
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(()-> calculate());
        CompletableFuture<Integer> square = future.thenApply(res-> res*res);
        System.out.println("Main thread");
        System.out.println(square.join());
        System.out.println("Finished...");
    }

    public static int calculate() {
        try {
            System.out.println(Thread.currentThread().getName());
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return 100;
    }
}
