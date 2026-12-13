package concurrency.q3;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

record User(int id, String name) {
};

public class CFuture1 {
    public static void main(String[] args) {

        CompletableFuture<User> user = CompletableFuture.supplyAsync(CFuture1::getUser);
        CompletableFuture<String> result = user.thenCompose(user1 -> getOrders(user1.id()));
        System.out.println(result.join());

        CompletableFuture<String> name = getUserName();
        CompletableFuture<Integer> score = getUserScore();
        CompletableFuture<String> student = name.thenCombine(score , (userName, value) -> userName + " has score " + value );
        System.out.println(student.join());
    }

    static User getUser() {
        try {
            Thread.sleep(1000);
            return new User(101, "Babu");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    static CompletableFuture<String> getOrders(int userId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
                return "Orders for user " + userId;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    static CompletableFuture<String> getUserName() {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Babu";
        });
    }

    static CompletableFuture<Integer> getUserScore() {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return 95;
        });
    }
}
