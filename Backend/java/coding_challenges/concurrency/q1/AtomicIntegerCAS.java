package concurrency.q1;

import java.util.concurrent.atomic.AtomicInteger;

class CounterWithAtomicVariable {
    private final AtomicInteger count = new AtomicInteger(0);

    public void increment() {
        count.incrementAndGet();
    }

    public int getCount() {
        return count.get();
    }
}

public class AtomicIntegerCAS {
    public static void main(String[] args) throws InterruptedException {
        CounterWithAtomicVariable counter = new CounterWithAtomicVariable();
        Thread[] threads = new Thread[10];
        Runnable runnable = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(runnable);
        }

        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println(counter.getCount());

    }
}
