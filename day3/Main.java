import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Workshop> workshops = Arrays.asList(
                new Workshop("Collections", "Java", 2),
                new Workshop("Git Basics", "Tools", 1),
                new Workshop("Streams", "Java", 3),
                new Workshop("SQL Joins", "Database", 2));

        System.out.println("Workshops lasting at least two days:");
        workshops.stream()
                .filter(workshop -> workshop.getDays() >= 2)
                .sorted(Comparator.comparingInt(Workshop::getDays)
                        .thenComparing(Workshop::getTitle))
                .forEach(System.out::println);

        Map<String, Long> countByCategory = workshops.stream()
                .collect(Collectors.groupingBy(Workshop::getCategory, Collectors.counting()));
        System.out.println("Count by category: " + countByCategory);
    }
}

class Workshop {
    private final String title;
    private final String category;
    private final int days;

    Workshop(String title, String category, int days) {
        this.title = title;
        this.category = category;
        this.days = days;
    }

    String getTitle() { return title; }
    String getCategory() { return category; }
    int getDays() { return days; }

    @Override
    public String toString() {
        return title + " (" + days + " day(s))";
    }
}