package concurrency.q1;

class CounterWithoutConcurrency {
    private int count = 0;

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

public class WithoutConcurrency {
    public static void main(String[] args) throws InterruptedException {
        CounterWithoutConcurrency counter = new CounterWithoutConcurrency();
        Thread[] threads = new Thread[10];
        Runnable runnable = () -> {
//            System.out.println("Current thread is ::" + Thread.currentThread().getName()  + " " + counter.getCount());
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(runnable);
        }

        for(Thread thread : threads){
            thread.start();
//            thread.join();
        }

        for(Thread thread: threads){
            thread.join(); // tells main thread to wait until i complete
        }

        System.out.println(counter.getCount());
    }
}
