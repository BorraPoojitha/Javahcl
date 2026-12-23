import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        String emailInput = "  learner@example.com  ";
        Optional<String> validEmail = Optional.ofNullable(emailInput)
                .map(String::trim)
                .filter(email -> email.contains("@") && email.contains("."));

        String contact = validEmail.orElse("No valid contact address");
        System.out.println("Contact: " + contact);
        validEmail.ifPresent(email -> System.out.println("Confirmation sent to " + email));

        String missingEmail = null;
        String fallback = Optional.ofNullable(missingEmail)
                .orElseGet(() -> "Please add an email address");
        System.out.println(fallback);
    }
}