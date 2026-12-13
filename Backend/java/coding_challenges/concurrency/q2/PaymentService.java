package concurrency.q2;

import java.util.concurrent.Callable;

public class PaymentService implements Callable<Boolean> {
    private final int orderId;

    public PaymentService(int orderId){
        this.orderId = orderId;
    }

    public boolean process(){
        try {
            Thread.sleep(1000);
            System.out.println("Order Processed for "+ orderId);
            return true;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Boolean call() throws Exception {

        Thread.sleep(1000);

        System.out.println(
                "Payment processed for order " + orderId
        );

        return true;    }
}
