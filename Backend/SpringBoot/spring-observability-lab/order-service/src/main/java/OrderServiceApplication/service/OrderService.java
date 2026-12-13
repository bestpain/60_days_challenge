package OrderServiceApplication.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class OrderService {

    public String createOrder() {

        simulateWork();

        return "Order created";
    }

    public String getOrder() {

        simulateWork();

        return "Order details";
    }

    public String slowOperation() {

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return "Slow operation completed";
    }

    public String failOperation() {

        throw new RuntimeException("Payment service unavailable");
    }

    private void simulateWork() {

        int delay = ThreadLocalRandom.current()
                .nextInt(50, 200);

        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
