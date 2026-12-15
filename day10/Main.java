import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> team = new ArrayList<>();
        team.add(new Developer("Asha", 101, "Java"));
        team.add(new Trainer("Ravi", 102, "Object-oriented programming"));

        // Polymorphism: each object provides its own introduce() implementation.
        for (Employee employee : team) {
            System.out.println(employee.introduce());
        }

        // Comparable provides a natural ordering by employee name.
        Collections.sort(team);
        System.out.println("Sorted team: " + team);
    }
}

abstract class Employee implements Comparable<Employee> {
    private final String name;
    private final int employeeId;

    Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    protected String getName() {
        return name;
    }

    protected int getEmployeeId() {
        return employeeId;
    }

    abstract String introduce();

    @Override
    public int compareTo(Employee other) {
        return name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return name + " (#" + employeeId + ")";
    }
}

class Developer extends Employee {
    private final String language;

    Developer(String name, int employeeId, String language) {
        super(name, employeeId);
        this.language = language;
    }

    @Override
    String introduce() {
        return "Developer " + getName() + " works with " + language;
    }
}

class Trainer extends Employee {
    private final String subject;

    Trainer(String name, int employeeId, String subject) {
        super(name, employeeId);
        this.subject = subject;
    }

    @Override
    String introduce() {
        return "Trainer " + getName() + " teaches " + subject;
    }
}
