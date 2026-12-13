package concurrency.q1;

import java.util.concurrent.locks.ReentrantLock;

class CounterWithReenteredLocking {
    ReentrantLock reentrantLock = new ReentrantLock();
    private int count = 0;

    public void increment() {
        reentrantLock.lock();
        try {
            count++;
        } finally {
            reentrantLock.unlock();
        }
    }

    public int getCount() {
        return count;
    }
}

public class ReentrantLocking {
    public static void main(String[] args) throws InterruptedException {
        CounterWithReenteredLocking counter = new CounterWithReenteredLocking();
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
