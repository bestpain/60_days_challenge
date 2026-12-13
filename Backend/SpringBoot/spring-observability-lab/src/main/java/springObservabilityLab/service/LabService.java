package springObservabilityLab.service;

import org.springframework.stereotype.Service;

@Service
public class LabService {

    public void createNewTask() {

        System.out.println("Request thread: " +
                Thread.currentThread().getName());

        Runnable runnable = () -> {
            System.out.println("Worker thread: " +
                    Thread.currentThread().getName());

            System.out.println("New Thread started::::");

            try {
                Thread.sleep(30000);
                System.out.println("New Thread completed::::");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Thread thread = new Thread(runnable);

        thread.start();
        try {
            thread.join();
            System.out.println(
                    Thread.currentThread().getName() +
                            " completed."
            );
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void createNewHeavyTask(){
        Thread thread = new Thread(()->{
            while(true){
               Math.sqrt(Math.random());
            }
        });

        thread.start();
        try {
            thread.join();
            System.out.println("task completed.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
