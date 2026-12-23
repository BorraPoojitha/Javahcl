import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class Main {
    public static void main(String[] args) {
        try {
            int quantity = parseQuantity("5");
            System.out.println("Quantity accepted: " + quantity);
            parseQuantity("-2");
        } catch (InvalidQuantityException | NumberFormatException e) {
            System.out.println("Could not accept quantity: " + e.getMessage());
        } finally {
            System.out.println("Quantity check complete");
        }

        // try-with-resources closes the BufferedReader even if reading fails.
        try (BufferedReader reader = new BufferedReader(
                new StringReader("Java\nCollections\nExceptions"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("Topic: " + line);
            }
        } catch (IOException e) {
            System.out.println("Read failed: " + e.getMessage());
        }
    }

    static int parseQuantity(String text) throws InvalidQuantityException {
        int quantity = Integer.parseInt(text);
        if (quantity <= 0) {
            throw new InvalidQuantityException("quantity must be positive");
        }
        return quantity;
    }
}

class InvalidQuantityException extends Exception {
    InvalidQuantityException(String message) {
        super(message);
    }
}
