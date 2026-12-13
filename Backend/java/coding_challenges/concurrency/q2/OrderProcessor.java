package concurrency.q2;

public class OrderProcessor implements Runnable{

    private final int orderId;

    public OrderProcessor(int orderId) {
        this.orderId = orderId;
    }

    @Override
    public void run() {
        System.out.println(
                "Processing order " + orderId +
                        " on " + Thread.currentThread().getName()
        );

        // simulate processing
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
