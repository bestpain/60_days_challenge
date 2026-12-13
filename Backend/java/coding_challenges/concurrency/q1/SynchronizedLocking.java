package concurrency.q1;

class CounterWithSynchronized {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

public class SynchronizedLocking {
    public static void main(String[] args) throws InterruptedException {
        CounterWithSynchronized counter = new CounterWithSynchronized();
        Thread[] threads = new Thread[10];
        Runnable runnable = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(runnable);
        }

        for(Thread thread : threads){
            thread.start();
        }

        for(Thread thread: threads){
            thread.join(); // tells main thread to wait until i complete
        }

        System.out.println(counter.getCount());
    }
}
