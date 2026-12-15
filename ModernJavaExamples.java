import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/** Modern Java examples; requires JDK 17 or later. */
public class ModernJavaExamples {
    public static void main(String[] args) {
        // Java 9 immutable collection factories and Java 10 local variable inference.
        var scores = List.of(92, 74, 85, 60);
        var courseWeeks = Map.of("Core Java", 4, "Modern Java", 3);

        // Standard functional interfaces, lambdas, and a method reference.
        Predicate<Integer> passing = value -> value >= 75;
        Function<Integer, String> label = value -> "Score: " + value;
        Consumer<String> printer = System.out::println;
        Supplier<String> reminder = () -> "Keep practicing";
        scores.stream()
                .filter(passing)
                .map(label)
                .forEach(printer);
        System.out.println(reminder.get());

        // Stream pipeline and Collectors API.
        List<String> passingLabels = scores.stream()
                .filter(passing)
                .map(value -> "score-" + value)
                .collect(Collectors.toList());
        System.out.println("Passing labels: " + passingLabels);

        // Optional avoids a direct null check chain; java.time supplies date types.
        String traineeName = null;
        String displayName = Optional.ofNullable(traineeName)
                .filter(name -> !name.isBlank())
                .map(String::strip)
                .orElse("Guest");
        System.out.println("Hello, " + displayName);
        System.out.println("Training date: " + LocalDate.now());

        // Java 14 switch expression and Java 16 record.
        Level level = Level.INTERMEDIATE;
        String nextStep = switch (level) {
            case BEGINNER -> "Practice classes and control flow";
            case INTERMEDIATE -> "Practice streams and collections";
            case ADVANCED -> "Practice concurrency and design";
        };
        TrainingCourse course = new TrainingCourse("Modern Java", courseWeeks.get("Modern Java"));
        System.out.println(course.name() + " lasts " + course.weeks() + " weeks: " + nextStep);

        // Java 17 sealed types and pattern matching for instanceof.
        Payment payment = new CardPayment("4242");
        if (payment instanceof CardPayment card) {
            System.out.println("Card ending in " + card.lastFour());
        } else if (payment instanceof CashPayment) {
            System.out.println("Cash payment");
        }

        // Java 15 text block and Java 11 String methods.
        String notice = """
                Modern Java practice
                Records, streams, and immutable collections
                """;
        notice.strip().lines().forEach(System.out::println);
        System.out.println("-".repeat(24));

        // CompletableFuture runs a small asynchronous calculation.
        int doubled = CompletableFuture.supplyAsync(() -> 21)
                .thenApply(value -> value * 2)
                .join();
        System.out.println("Async result: " + doubled);
    }
}

record TrainingCourse(String name, int weeks) { }

sealed interface Payment permits CardPayment, CashPayment { }

record CardPayment(String lastFour) implements Payment { }

record CashPayment() implements Payment { }

enum Level {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}