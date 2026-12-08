import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GradeManager {

    static final int SUBJECTS = 5;

    // Student class
    static class Student {
        private final String name;
        private final int rollNumber;
        private final int[] marks;

        // Constructor
        Student(String name, int rollNumber, int[] marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks.clone();
        }

        // Getter methods
        String getName() {
            return name;
        }

        int getRollNumber() {
            return rollNumber;
        }

        // Calculate total marks
        int total() {
            int sum = 0;

            for (int mark : marks) {
                sum += mark;
            }

            return sum;
        }

        // Calculate percentage
        double percentage() {
            return total() / (double) SUBJECTS;
        }

        // Calculate grade
        String grade() {
            double p = percentage();

            if (p >= 90) {
                return "A";
            } else if (p >= 75) {
                return "B";
            } else if (p >= 60) {
                return "C";
            } else if (p >= 40) {
                return "D";
            } else {
                return "F";
            }
        }
    }

    // Read and validate integer input
    static int readInt(Scanner in, String prompt,
                       int min, int max) {

        while (true) {
            System.out.print(prompt);

            if (!in.hasNextLine()) {
                throw new IllegalStateException(
                    "Input ended unexpectedly."
                );
            }

            String line = in.nextLine().trim();

            try {
                int number = Integer.parseInt(line);

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println(
                    "Invalid input! Enter a number between "
                    + min + " and " + max + "."
                );

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a whole number."
                );
            }
        }
    }

    // Check duplicate roll numbers
    static boolean isDuplicate(List<Student> students, int roll) {

        for (Student student : students) {
            if (student.getRollNumber() == roll) {
                return true;
            }
        }

        return false;
    }

    // Read a unique roll number
    static int readUniqueRoll(Scanner in,
                              List<Student> students) {

        while (true) {

            int roll = readInt(
                in, "Roll number: ", 1, 99999
            );

            if (!isDuplicate(students, roll)) {
                return roll;
            }

            System.out.println(
                "Duplicate roll number! Please enter another."
            );
        }
    }

    // Read and validate student name
    static String readName(Scanner in, int studentNumber) {

        while (true) {

            System.out.print(
                "Name of student " + studentNumber + ": "
            );

            if (!in.hasNextLine()) {
                throw new IllegalStateException(
                    "Input ended unexpectedly."
                );
            }

            String name = in.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println(
                "Invalid name! Name cannot be empty."
            );
        }
    }

    // Print student report
    static void printStudent(Student student) {

        System.out.printf(
            "%-10d %-22s %-10d %-12.2f %-10s%n",
            student.getRollNumber(),
            student.getName(),
            student.total(),
            student.percentage(),
            student.grade()
        );
    }

    // Display all student records
    static void displayReport(List<Student> students) {

        System.out.println(
            "\n========== STUDENT REPORT =========="
        );

        System.out.printf(
            "%-10s %-22s %-10s %-12s %-10s%n",
            "Roll", "Name", "Total", "Percentage", "Grade"
        );

        System.out.println(
            "------------------------------------------------------------"
        );

        for (Student student : students) {
            printStudent(student);
        }
    }

    // Find and display class topper
    static void displayTopper(List<Student> students) {

        Student topper = students.get(0);

        for (Student student : students) {

            if (student.total() > topper.total()) {
                topper = student;
            }
        }

        System.out.println(
            "\n========== CLASS TOPPER =========="
        );

        System.out.println(
            "Class topper: " + topper.getName()
            + " (roll " + topper.getRollNumber()
            + ") with " + topper.total() + " / 500."
        );
    }

    // Search student using roll number
    static void searchStudent(Scanner in,
                              List<Student> students) {

        while (true) {

            int searchRoll = readInt(
                in,
                "\nRoll number to search (0 to quit): ",
                0,
                99999
            );

            if (searchRoll == 0) {
                System.out.println(
                    "Search completed. Thank you!"
                );
                break;
            }

            boolean found = false;

            for (Student student : students) {

                if (student.getRollNumber() == searchRoll) {

                    System.out.println("\nStudent found:");

                    System.out.printf(
                        "%-10s %-22s %-10s %-12s %-10s%n",
                        "Roll", "Name", "Total",
                        "Percentage", "Grade"
                    );

                    printStudent(student);

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println(
                    "No student found with roll number "
                    + searchRoll
                );
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        List<Student> students = new ArrayList<>();

        System.out.println(
            "========== STUDENT GRADE MANAGER =========="
        );

        // Read number of students
        int count = readInt(
            in, "How many students? ", 1, 100
        );

        // Read student details
        for (int i = 1; i <= count; i++) {

            System.out.println(
                "\nEnter details for Student " + i
            );

            String name = readName(in, i);

            // Read unique roll number
            int roll = readUniqueRoll(in, students);

            // Read marks for five subjects
            int[] marks = new int[SUBJECTS];

            for (int s = 0; s < SUBJECTS; s++) {

                marks[s] = readInt(
                    in,
                    "Marks in subject " + (s + 1) + " (0-100): ",
                    0,
                    100
                );
            }

            // Create and store student
            Student student = new Student(
                name, roll, marks
            );

            students.add(student);

            System.out.println(
                "Student details saved successfully!"
            );
        }

        // Display student report
        displayReport(students);

        // Display class topper
        displayTopper(students);

        // Search students by roll number
        searchStudent(in, students);

        in.close();
    }
}