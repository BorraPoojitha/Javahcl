import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.ArrayDeque;

/** Small examples of core Java language and library features. */
public class CoreJavaExamples {
    public static void main(String[] args) {
        // Primitives, reference types, boxing, casting, and parsing.
        int score = 87;
        Integer boxedScore = score;
        double percentage = (double) score / 100;
        int parsedCount = Integer.parseInt("3");
        System.out.println("Score: " + boxedScore + ", percentage: " + percentage);

        // Branching and loops.
        if (score >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Try again");
        }
        String grade;
        switch (score / 10) {
            case 10:
            case 9:
                grade = "A";
                break;
            case 8:
                grade = "B";
                break;
            default:
                grade = "C or below";
        }
        System.out.println("Grade: " + grade);
        for (int i = 0; i < parsedCount; i++) {
            System.out.println("for loop item " + i);
        }
        int countdown = 2;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown--);
        }

        // Classes, constructors, this/super, interfaces, inheritance, and polymorphism.
        List<Person> people = new ArrayList<>();
        people.add(new Student("Mira", 102));
        people.add(new Mentor("Dev", "Collections"));
        for (Person person : people) {
            System.out.println(person.describe());
        }

        // Collections and sorting with Comparator.
        List<String> names = new ArrayList<>(List.of("Zara", "Asha", "Ravi"));
        names.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        Set<String> uniqueNames = new HashSet<>(names);
        Map<Integer, String> byId = new HashMap<>();
        byId.put(102, "Mira");
        Map<String, Integer> sortedScores = new TreeMap<>();
        sortedScores.put("Mira", score);
        Queue<String> tasks = new ArrayDeque<>();
        tasks.offer("Review generics");
        System.out.println("Sorted names: " + names + "; unique count: " + uniqueNames.size());
        System.out.println("Student map: " + byId + "; sorted scores: " + sortedScores);
        System.out.println("Next task: " + tasks.poll());

        // Generic class, bounded type parameter, and wildcard upper bound.
        Box<String> topic = new Box<>("Generics");
        System.out.println("Box contains: " + topic.get());
        System.out.println("Larger score: " + larger(87, 91));
        printNumbers(List.of(2, 4, 6));

        // Checked custom exception, throw/throws, catch, and finally.
        try {
            System.out.println("Validated score: " + validateScore("95"));
            validateScore("-1");
        } catch (InvalidScoreException e) {
            System.out.println("Invalid score: " + e.getMessage());
        } finally {
            System.out.println("Score validation finished");
        }

        // try-with-resources closes the reader automatically.
        try (BufferedReader reader = new BufferedReader(new StringReader("First line\nSecond line"))) {
            System.out.println("Read from resource: " + reader.readLine());
        } catch (IOException e) {
            System.out.println("Could not read text: " + e.getMessage());
        }
    }

    static <T extends Comparable<? super T>> T larger(T first, T second) {
        return first.compareTo(second) >= 0 ? first : second;
    }

    static void printNumbers(List<? extends Number> numbers) {
        System.out.println("Numbers: " + numbers);
    }

    static int validateScore(String input) throws InvalidScoreException {
        int value = Integer.parseInt(input);
        if (value < 0 || value > 100) {
            throw new InvalidScoreException("must be between 0 and 100");
        }
        return value;
    }
}

interface Describable {
    String describe();
}

abstract class Person implements Describable {
    private final String name;

    Person(String name) {
        this.name = name;
    }

    protected String getName() {
        return name;
    }
}

class Student extends Person implements Comparable<Student> {
    private final int studentId;

    Student(String name, int studentId) {
        super(name);
        this.studentId = studentId;
    }

    @Override
    public String describe() {
        return "Student " + getName() + " (ID " + studentId + ")";
    }

    @Override
    public int compareTo(Student other) {
        return getName().compareTo(other.getName());
    }
}

class Mentor extends Person {
    private final String topic;

    Mentor(String name, String topic) {
        super(name);
        this.topic = topic;
    }

    @Override
    public String describe() {
        return "Mentor " + getName() + " teaches " + topic;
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

class InvalidScoreException extends Exception {
    InvalidScoreException(String message) {
        super(message);
    }
}