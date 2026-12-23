import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        Map<Integer, String> studyPlan = new TreeMap<>();
        studyPlan.put(1, "Review variables and types");
        studyPlan.put(2, "Practice decisions and loops");
        studyPlan.put(3, "Build a small Java class");

        System.out.println("Study plan for the week");
        studyPlan.forEach((day, topic) ->
                System.out.println("Day " + day + ": " + topic));
    }
}