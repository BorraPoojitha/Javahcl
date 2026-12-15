public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread reservation = new Thread(() ->
                System.out.println("Seat reserved for the workshop"));
        Thread confirmation = new Thread(() ->
                System.out.println("Confirmation message prepared"));

        reservation.start();
        confirmation.start();
        reservation.join();
        confirmation.join();
        System.out.println("Both tasks have finished");
    }
}