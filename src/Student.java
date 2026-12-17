
import java.util.ArrayList;
import java.util.List;

    public class Student extends person {
        private int studentId;
        private List<String> enrolledCourses;
        private static int studentCount = 0;

        public Student(String name, int age, int studentId)
                throws InvalidAgeException {
            super(name, age);

            if (age < 18) {
                throw new InvalidAgeException("Student must be at least 18");
            }

            this.studentId = studentId;
            this.enrolledCourses = new ArrayList<>();
            studentCount++;
        }

        public int getStudentId() {
            return studentId;
        }

        public List<String> getEnrolledCourses() {
            return new ArrayList<>(enrolledCourses);
        }

        public void enrollCourse(String courseName) {
            enrolledCourses.add(courseName);
        }

        @Override
        public String getDetails() {
            return "Student ID: " + studentId
                    + ", Name: " + getName()
                    + ", Age: " + getAge()
                    + ", Courses: " + enrolledCourses;
        }

        public static int getStudentCount() {
            return studentCount;
        }

        public static class Course {
            private String courseName;
            private int capacity;

            public Course(String courseName, int capacity) {
                this.courseName = courseName;
                this.capacity = capacity;
            }

            public String getCourseName() {
                return courseName;
            }

            public int getCapacity() {
                return capacity;
            }
        }
    }

