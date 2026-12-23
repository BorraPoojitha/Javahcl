import java.util.concurrent.CompletableFuture;

public class Main {
    public static void main(String[] args) {
        CompletableFuture<Integer> availableSeats = CompletableFuture.supplyAsync(() -> 24);
        CompletableFuture<Integer> registeredLearners = CompletableFuture.supplyAsync(() -> 18);

        CompletableFuture<String> status = availableSeats.thenCombine(
                registeredLearners,
                (seats, learners) -> {
                    int remaining = seats - learners;
                    return remaining + " seats remain";
                });

        System.out.println(status.join());
    }
}