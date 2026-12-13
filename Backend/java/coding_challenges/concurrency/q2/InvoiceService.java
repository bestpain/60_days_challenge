package concurrency.q2;

public class InvoiceService {
    public void generateInvoice(int orderId) throws Exception {
        Thread.sleep(1000);
        System.out.println("Invoice generated for "+ orderId);
    }
}
