package concurrency.q2;

public class NotificationService {
    public void sendNotification(int orderId) throws Exception {
        Thread.sleep(1000);
        System.out.println("Order Completed "+ orderId);
    }
}
