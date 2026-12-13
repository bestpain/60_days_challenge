package concurrency.q2;

class InventoryService {

    public boolean checkInventory(int orderId) throws Exception {
        Thread.sleep(2000);
        return true;
    }
}