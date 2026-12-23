import java.util.function.BiFunction;

@FunctionalInterface
interface PriceRule {
    double apply(double amount);
}

public class Main {
    public static void main(String[] args) {
        PriceRule tax = amount -> amount * 0.08;
        PriceRule discount = amount -> amount * 0.12;
        BiFunction<Double, Integer, Double> subtotal = (price, quantity) -> price * quantity;

        double itemPrice = 42.50;
        int quantity = 3;
        double beforeTax = subtotal.apply(itemPrice, quantity);
        double saved = discount.apply(beforeTax);
        double due = beforeTax - saved + tax.apply(beforeTax - saved);

        System.out.println("Subtotal: " + beforeTax);
        System.out.println("Discount: " + saved);
        System.out.println("Amount due with tax: " + due);
    }
}