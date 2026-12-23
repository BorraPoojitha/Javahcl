import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Integer> quizScores = Arrays.asList(58, 73, 91, 67, 84);
        Predicate<Integer> passed = score -> score >= 70;
        Consumer<Integer> printPassedScore = score ->
                System.out.println("Passed with " + score + " points");

        quizScores.stream()
                .filter(passed)
                .forEach(printPassedScore);
    }
}