import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(103, "Mira", 88));
        students.add(new Student(101, "Asha", 94));
        students.add(new Student(102, "Ravi", 76));

        // Comparable gives Student a natural order by ID.
        students.sort(Comparator.naturalOrder());
        System.out.println("By student ID: " + students);

        // Comparator supplies another ordering without changing the class.
        students.sort(Comparator.comparingInt(Student::getScore).reversed());
        System.out.println("By score: " + students);

        Set<String> cities = new HashSet<>();
        cities.add("Hyderabad");
        cities.add("Chennai");
        cities.add("Hyderabad");

        Map<Integer, Student> byId = new HashMap<>();
        for (Student student : students) {
            byId.put(student.getId(), student);
        }
        Map<String, Integer> sortedScores = new TreeMap<>();
        for (Student student : students) {
            sortedScores.put(student.getName(), student.getScore());
        }

        Queue<String> tasks = new ArrayDeque<>();
        tasks.offer("Check attendance");
        tasks.offer("Publish scores");
        System.out.println("Unique cities: " + cities);
        System.out.println("Student 101: " + byId.get(101));
        System.out.println("Scores by name: " + sortedScores);
        System.out.println("Next task: " + tasks.poll());

        // Generic container, bounded type parameter, and wildcard type.
        Box<List<Student>> classList = new Box<>(students);
        System.out.println("Students in box: " + classList.get().size());
        System.out.println("Higher score: " + higher(88, 94));
        printNumbers(List.of(10, 20.5, 30));
    }

    static <T extends Comparable<? super T>> T higher(T first, T second) {
        return first.compareTo(second) >= 0 ? first : second;
    }

    static void printNumbers(List<? extends Number> values) {
        System.out.println("Numbers: " + values);
    }
}

class Student implements Comparable<Student> {
    private final int id;
    private final String name;
    private final int score;

    Student(int id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    int getId() { return id; }
    String getName() { return name; }
    int getScore() { return score; }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(id, other.id);
    }

    @Override
    public String toString() {
        return name + "(id=" + id + ", score=" + score + ")";
    }
}

class Box<T> {
    private final T value;

    Box(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}
