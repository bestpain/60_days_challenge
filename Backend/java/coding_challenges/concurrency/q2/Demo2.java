package concurrency.q2;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Demo2 {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

//        Future<Boolean> future = executorService.submit(new PaymentService(100));

//        try {
//            System.out.println("Before get");
//            Boolean result = future.get();
//            System.out.println("After get");
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }finally {
//            executorService.shutdown();
//        }

//        try {
//            Instant start = Instant.now();
//            System.out.println("Execution Started::: " + start);
//            PaymentService paymentService = new PaymentService(100);
//            new InventoryService().checkInventory(100);
//            new ShippingService().shipProduct(100);
//            new InvoiceService().generateInvoice(100);
//            new NotificationService().sendNotification(100);
//            System.out.println("Execution time::: " + Duration.between(start, Instant.now()).toMillis());
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }


        Future<Boolean> paymentFuture =
                executorService.submit(() -> new PaymentService(100).process());

        Future<Boolean> inventoryFuture =
                executorService.submit(() -> new InventoryService().checkInventory(100));

        Future<Double> shippingFuture =
                executorService.submit(() -> new ShippingService().shipProduct(100));

        try {
            Boolean payment = paymentFuture.get();
            Boolean inventory = inventoryFuture.get();
            Double shipping = shippingFuture.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

    }
}
