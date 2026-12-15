import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {
        ExecutorService workers = Executors.newFixedThreadPool(2);
        try {
            Callable<Integer> countLessons = () -> 14;
            Callable<String> buildMessage = () -> "Training schedule is ready";
            Future<Integer> lessonCount = workers.submit(countLessons);
            Future<String> message = workers.submit(buildMessage);

            System.out.println(message.get());
            System.out.println("Lesson count: " + lessonCount.get());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Waiting for a task was interrupted");
        } catch (ExecutionException e) {
            System.out.println("A task failed: " + e.getCause());
        } finally {
            workers.shutdown();
        }
    }
}