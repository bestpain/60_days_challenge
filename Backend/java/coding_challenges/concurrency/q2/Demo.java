package concurrency.q2;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class Demo {
    public static void main(String[] args) {

        Thread t1 = new Thread(new OrderProcessor(101));
        Thread t2 = new Thread(new OrderProcessor(102));
        Thread t3 = new Thread(new OrderProcessor(103));

        Instant start = Instant.now();
        System.out.println("Execution Started::: " + start);
        t1.start();
        t2.start();
        t3.start();
        System.out.println("Execution time::: " + Duration.between(start, Instant.now()).toMillis());

        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 1; i < 30; i++) {
            int orderId = i;
            executor.execute(new OrderProcessor(orderId));
        }

        executor.shutdown();
    }
}
