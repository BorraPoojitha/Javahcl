
import java.util.List;
import java.util.Map;

public class StudentRegistration {
    public static void main(String[] args) {

        // 1. Create an immutable course list
        List<String> courses = List.of(
            "Java", "Python", "DBMS", "Web Development"
        );

        // 2. Create an immutable student map
        Map<Integer, String> students = Map.of(
            101, "  Ravi  ",
            102, "Priya",
            103, "Arjun",
            104, "   "
        );

        // 3. Display all available courses
        System.out.println("Available Courses:");
        courses.forEach(System.out::println);

        // 4. Retrieve a student using ID
        int id = 101;
        String name = students.get(id);
        System.out.println("\nStudent ID: " + id);
        System.out.println("Student Name: " + name);

        // 5. Check whether a student name is blank
        System.out.println("\nIs student 104 name blank? "
                + students.get(104).isBlank());

        // 6. Remove unnecessary spaces
        String cleanName = name.strip();
        System.out.println("Name after strip(): " + cleanName);

        // 7. Welcome message using repeat()
        System.out.println("=".repeat(30));
        System.out.println("Welcome, " + cleanName + "!");
        System.out.println("=".repeat(30));

        // 8. Display course names using lines()
        String courseNames = "Java\nPython\nDBMS\nWeb Development";

        System.out.println("\nCourses using lines():");
        courseNames.lines().forEach(System.out::println);

        // Bonus 1: Add a new course
        try {
            courses.add("C++");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nCannot add a new course.");
            System.out.println("Exception: " + e);
        }

        // Bonus 2: Update a student name
        try {
            students.put(101, "Rahul");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nCannot update student name.");
            System.out.println("Exception: " + e);
        }
    }
}
