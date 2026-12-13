package concurrency.q3;

import java.util.concurrent.CompletableFuture;

public class CFuture2 {
    public static void main(String[] args) {

        CompletableFuture<String> profile =
                getProfile();

        CompletableFuture<String> orders =
                getOrders();

        CompletableFuture<String> recommendations =
                getRecommendations();

        CompletableFuture<Void> result =
                CompletableFuture.allOf(
                        profile,
                        orders,
                        recommendations
                );

        result.join();

        CompletableFuture<String> finalResult = profile.thenCombine(orders , (profileResult, orderResult) -> profileResult + " " + orderResult)
                .thenCombine(recommendations, (profileAndOrder, recommendationsResult) -> profileAndOrder + " "+ recommendationsResult );

        System.out.println(finalResult.join());

        System.out.println("All services completed");
    }

    static CompletableFuture<String> getProfile() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(1000);
            return "Profile";
        });
    }

    static CompletableFuture<String> getOrders() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(1500);
            return "Orders";
        });
    }

    static CompletableFuture<String> getRecommendations() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(1200);
            return "Recommendations";
        });
    }

    static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
