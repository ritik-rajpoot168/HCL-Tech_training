//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DatabaseManager database = new DatabaseManager();

        try (Scanner scanner = new Scanner(System.in)) {
            int operationCount = Integer.parseInt(scanner.nextLine().trim());

            for (int i = 0; i < operationCount; i++) {
                String line = scanner.nextLine().trim();

                try {
                    if (line.startsWith("ADD ")) {
                        String[] parts = line.split("\\s+");

                        String name = parts[1];
                        int age = Integer.parseInt(parts[2]);
                        int studentId = Integer.parseInt(parts[3]);

                        Student student =
                                new Student(name, age, studentId);

                        database.addStudent(student);
                        System.out.println("Student added successfully");

                    } else if (line.startsWith("ENROLL ")) {
                        String[] parts = line.split("\\s+", 3);

                        int studentId = Integer.parseInt(parts[1]);
                        String courseName = parts[2];

                        database.enrollStudent(studentId, courseName);
                        System.out.println("Enrolled successfully");

                    } else if (line.equals("VIEW_ALL")) {
                        database.viewAllStudents();

                    } else if (line.startsWith("DELETE ")) {
                        String[] parts = line.split("\\s+");

                        int studentId = Integer.parseInt(parts[1]);

                        if (database.deleteStudent(studentId)) {
                            System.out.println("Student deleted successfully");
                        } else {
                            System.out.println("Student not found");
                        }

                    } else {
                        System.out.println("Unknown operation: " + line);
                    }

                } catch (InvalidAgeException e) {
                    System.out.println("Invalid age");
                } catch (CourseFullException e) {
                    System.out.println("Course is full");
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Invalid input: " + line);
                }
            }
        }
    }
}