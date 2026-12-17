import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseManager {
    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/stu_enroll";
    private static final String USER = "root";
    private static final String PASSWORD = "Ritik123@";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addStudent(Student student) throws SQLException {
        String sql = """
                INSERT INTO students (student_id, name, age)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, student.getStudentId());
            statement.setString(2, student.getName());
            statement.setInt(3, student.getAge());
            statement.executeUpdate();
        }
    }

    public void enrollStudent(int studentId, String courseName)
            throws SQLException, CourseFullException {
        try (Connection connection = connect()) {
            String studentSql =
                    "SELECT student_id FROM students WHERE student_id = ?";

            try (PreparedStatement statement =
                         connection.prepareStatement(studentSql)) {
                statement.setInt(1, studentId);

                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        throw new SQLException("Student not found");
                    }
                }
            }

            String courseSql =
                    "SELECT capacity FROM courses WHERE course_name = ?";

            int capacity;

            try (PreparedStatement statement =
                         connection.prepareStatement(courseSql)) {
                statement.setString(1, courseName);

                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        throw new SQLException("Course not found");
                    }

                    capacity = result.getInt("capacity");
                }
            }

            String countSql =
                    "SELECT COUNT(*) FROM enrollments WHERE course_name = ?";

            try (PreparedStatement statement =
                         connection.prepareStatement(countSql)) {
                statement.setString(1, courseName);

                try (ResultSet result = statement.executeQuery()) {
                    result.next();

                    if (result.getInt(1) >= capacity) {
                        throw new CourseFullException("Course is full");
                    }
                }
            }

            String insertSql = """
                    INSERT INTO enrollments (student_id, course_name)
                    VALUES (?, ?)
                    """;

            try (PreparedStatement statement =
                         connection.prepareStatement(insertSql)) {
                statement.setInt(1, studentId);
                statement.setString(2, courseName);
                statement.executeUpdate();
            }
        }
    }

    public void viewAllStudents() throws SQLException {
        String sql = """
                SELECT s.student_id, s.name, s.age,
                       COALESCE(
                           GROUP_CONCAT(e.course_name ORDER BY e.course_name),
                           ''
                       ) AS courses
                FROM students s
                LEFT JOIN enrollments e
                    ON s.student_id = e.student_id
                GROUP BY s.student_id, s.name, s.age
                ORDER BY s.student_id
                """;

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                System.out.println(
                        "Student ID: " + result.getInt("student_id")
                                + ", Name: " + result.getString("name")
                                + ", Age: " + result.getInt("age")
                                + ", Courses: [" + result.getString("courses") + "]"
                );
            }
        }
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() > 0;
        }
    }
}
