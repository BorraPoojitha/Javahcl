import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        var prices = Map.of("Lunch", 240, "Dinner", 320);
        var menu = List.of("Lunch", "Dinner");

        for (String item : menu) {
            var price = prices.get(item);
            System.out.println(item + " costs " + price);
        }

        // A record provides a compact immutable data carrier.
        Course course = new Course("Modern Java", 5);
        System.out.println(course.name() + " is " + course.weeks() + " weeks long");

        // Sealed types restrict which classes may implement Payment.
        Payment payment = new CardPayment("4242");
        if (payment instanceof CardPayment card) {
            System.out.println("Card ending " + card.lastFour());
        } else if (payment instanceof CashPayment) {
            System.out.println("Cash payment selected");
        }

        // Switch expressions return a value; text blocks make multiline text readable.
        String level = switch (course.weeks()) {
            case 1, 2 -> "short";
            case 3, 4, 5 -> "standard";
            default -> "extended";
        };
        String summary = """
                Course: %s
                Duration: %d weeks (%s)
                """.formatted(course.name(), course.weeks(), level);
        System.out.println(summary.strip());
        System.out.println("Name has only spaces? " + "   ".isBlank());
    }
}

record Course(String name, int weeks) { }

sealed interface Payment permits CardPayment, CashPayment { }

record CardPayment(String lastFour) implements Payment { }

record CashPayment() implements Payment { }
