package concurrency.q2;

public class ShippingService {
    public Double shipProduct(int orderId) throws Exception {
        Thread.sleep(2000);
        System.out.println("Product for "+ orderId + " shipped");
        return 99.99;
    }
}
