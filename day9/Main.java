import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Primitive and reference values, constants, casting, and parsing.
        final int passingMark = 40;
        int[] marks = {82, 67, 91, 35};
        double average = (double) Arrays.stream(marks).sum() / marks.length;
        String studentCountText = "4";
        int studentCount = Integer.parseInt(studentCountText);

        System.out.println("Students: " + studentCount);
        System.out.println("Average: " + average);

        // if/else, switch, for, enhanced for, while, continue, and break.
        for (int mark : marks) {
            if (mark < passingMark) {
                System.out.println(mark + " needs a retake");
                continue;
            }
            String grade;
            switch (mark / 10) {
                case 10:
                case 9:
                    grade = "A";
                    break;
                case 8:
                    grade = "B";
                    break;
                case 7:
                    grade = "C";
                    break;
                default:
                    grade = "Pass";
            }
            System.out.println(mark + " -> " + grade);
        }

        int attempts = 0;
        while (attempts < 3) {
            attempts++;
            if (attempts == 2) {
                System.out.println("Stopping at attempt " + attempts);
                break;
            }
        }
    }
}
