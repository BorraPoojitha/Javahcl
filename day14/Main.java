import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Course> catalog = new ArrayList<>();
        catalog.add(new Course("Core Java", "Programming", 4));
        catalog.add(new Course("Git Basics", "Tools", 2));
        catalog.add(new Course("Modern Java", "Programming", 3));

        Student student = new Student("Poojitha");
        try {
            student.enroll(catalog.get(0));
            student.enroll(catalog.get(2));
            student.enroll(catalog.get(0)); // duplicate enrollment demonstrates validation
        } catch (AlreadyEnrolledException e) {
            System.out.println("Enrollment message: " + e.getMessage());
        }

        List<String> courseNames = student.getCourses().stream()
                .sorted(Comparator.comparing(Course::getTitle))
                .map(Course::getTitle)
                .collect(Collectors.toList());
        System.out.println(student.getName() + " enrolled in: " + courseNames);

        double totalWeeks = student.getCourses().stream()
                .mapToInt(Course::getWeeks)
                .sum();
        System.out.println("Total study time: " + totalWeeks + " weeks");
    }
}

class Course {
    private final String title;
    private final String category;
    private final int weeks;

    Course(String title, String category, int weeks) {
        this.title = title;
        this.category = category;
        this.weeks = weeks;
    }

    String getTitle() { return title; }
    String getCategory() { return category; }
    int getWeeks() { return weeks; }
}

class Student {
    private final String name;
    private final List<Course> courses = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }

    String getName() { return name; }
    List<Course> getCourses() { return new ArrayList<>(courses); }

    void enroll(Course course) throws AlreadyEnrolledException {
        boolean alreadyEnrolled = courses.stream()
                .anyMatch(existing -> existing.getTitle().equals(course.getTitle()));
        if (alreadyEnrolled) {
            throw new AlreadyEnrolledException(name + " is already enrolled in " + course.getTitle());
        }
        courses.add(course);
    }
}

class AlreadyEnrolledException extends Exception {
    AlreadyEnrolledException(String message) {
        super(message);
    }
}
