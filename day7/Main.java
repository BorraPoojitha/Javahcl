import java.util.concurrent.CompletableFuture;

public class Main {
    public static void main(String[] args) {
        CompletableFuture<Void> result = CompletableFuture
                .supplyAsync(() -> "java collections")
                .thenApply(String::toUpperCase)
                .thenAccept(message -> System.out.println("Today's topic: " + message));

        result.join();
    }
}