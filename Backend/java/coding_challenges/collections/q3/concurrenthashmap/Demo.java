package collections.q3.concurrenthashmap;


import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class MyThread extends Thread {

    private Map<String, Integer> conncurrentHashMap;

    private int value;

    public MyThread(Map<String, Integer> chm, int value) {
        conncurrentHashMap = chm;
        this.value = value;
    }

    @Override
    public void run() {
        System.out.println("yyooo " + Thread.currentThread().getName());
//        conncurrentHashMap.put("apple", value);
        conncurrentHashMap.merge("apple",1, (old, newVal) -> Integer.valueOf(newVal+ old));
    }
}

public class Demo {
    public static void main(String[] args) {
        Map<String, Integer> cart = new ConcurrentHashMap<>();
        int value = 100;
        cart.put("apple", 100);
        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            value = value +100;
            threads[i] = new MyThread(cart, value);
        }

        for(Thread thread : threads){
            thread.start();
        }

        for(Thread thread: threads){
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(cart);
    }
}
