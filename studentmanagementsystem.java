import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Abstraction: base class for a person
abstract class Person {
    protected String name;
    protected String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Encapsulation: getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public abstract void displayDetails();

    @Override
    public String toString() {
        return "Person[name=" + name + ", email=" + email + "]";
    }
}

// Correct class design: separate class for a course
class Course {
    private String courseCode;
    private String courseName;
    private int creditHours;

    public Course(String courseCode, String courseName, int creditHours) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.creditHours = creditHours;
    }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public int getCreditHours() { return creditHours; }
    public void setCreditHours(int creditHours) { this.creditHours = creditHours; }

    @Override
    public String toString() {
        return courseCode + " - " + courseName + " (" + creditHours + " credit hrs)";
    }
}

// Inheritance & Polymorphism: Student extends Person
class Student extends Person {
    private int studentId;
    private double marks;
    private Course course;

    public Student(int studentId, String name, String email,
                   double marks, Course course) {
        super(name, email);
        this.studentId = studentId;
        this.marks = marks;
        this.course = course;
    }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public String getGrade() {
        if (marks >= 70) return "A";
        if (marks >= 60) return "B";
        if (marks >= 50) return "C";
        if (marks >= 40) return "D";
        return "F (Fail)";
    }

    public String getRemark() {
        switch (getGrade().charAt(0)) {
            case 'A': return "Distinction";
            case 'B': return "Credit";
            case 'C': return "Pass";
            case 'D': return "Marginal Pass";
            default: return "Fail - Retake Required";
        }
    }

    @Override
    public void displayDetails() {
        String line = new String(new char[47]).replace("\0", "-");
        System.out.println(line);
        System.out.printf("  Student ID  : %d%n", studentId);
        System.out.printf("  Name        : %s%n", name);
        System.out.printf("  Email       : %s%n", email);
        System.out.printf("  Course      : %s%n", course.toString());
        System.out.printf("  Marks       : %.1f / 100%n", marks);
        System.out.printf("  Grade       : %s%n", getGrade());
        System.out.printf("  Remark      : %s%n", getRemark());
        System.out.println(line);
    }

    @Override
    public String toString() {
        return String.format("Student[id=%d, name=%s, marks=%.1f, grade=%s]",
                studentId, name, marks, getGrade());
    }
}

// Correct class design: manager for handling students
class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("  + Added: " + student.getName() + " (ID: " + student.getStudentId() + ")");
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) return s;
        }
        return null;
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("  No students enrolled.\n");
            return;
        }

        System.out.println("\n  ================================================");
        System.out.println("          STUDENT MANAGEMENT SYSTEM             ");
        System.out.println("  ================================================");

        for (Person p : students) {
            p.displayDetails();
        }

        System.out.println("  Total students: " + students.size());
        System.out.println("  ================================================\n");
    }

    public void printGradeSummary() {
        if (students.isEmpty()) {
            System.out.println("  No students enrolled.\n");
            return;
        }

        System.out.println("\n  --- Grade Summary -----------------------------");
        System.out.printf("  %-6s %-20s %-8s %s%n", "ID", "Name", "Marks", "Grade");
        System.out.println("  ---------------------------------------------");

        for (Student s : students) {
            System.out.printf("  %-6d %-20s %-8.1f %s%n",
                    s.getStudentId(), s.getName(), s.getMarks(), s.getGrade());
        }

        System.out.println("  ---------------------------------------------\n");
    }

    public void printToStringDemo() {
        if (students.isEmpty()) {
            System.out.println("  No students enrolled.\n");
            return;
        }

        for (Person p : students) {
            System.out.println("  " + p);
        }

        System.out.println();
    }
}

// Main class to run the program
public class StudentManagementSystem {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        printBanner();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("  Enter choice: ");

            switch (choice) {
                case 1: addStudentFlow(manager); break;
                case 2: manager.displayAllStudents(); break;
                case 3: manager.printGradeSummary(); break;
                case 4: searchStudentFlow(manager); break;
                case 5: manager.printToStringDemo(); break;
                case 0:
                    System.out.println("\n  Goodbye!\n");
                    running = false;
                    break;
                default:
                    System.out.println("  Invalid option. Choose 0-5.\n");
            }
        }
        scanner.close();
    }

    private static void printBanner() {
        System.out.println();
        System.out.println("  ================================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM  v1.0           ");
        System.out.println("       Object Oriented Software Design            ");
        System.out.println("  ================================================\n");
    }

    private static void printMenu() {
        System.out.println("  --- Main Menu -----------------------------------");
        System.out.println("  1. Add a new student");
        System.out.println("  2. Display all students");
        System.out.println("  3. Print grade summary");
        System.out.println("  4. Search student by ID");
        System.out.println("  5. Polymorphism demo (toString)");
        System.out.println("  0. Exit");
        System.out.println("  -------------------------------------------------");
    }

    private static void addStudentFlow(StudentManager manager) {
        System.out.println("\n  -- Add New Student ------------------------------");

        int studentId = readInt("  Student ID    : ");
        String name = readString("  Full Name     : ");
        String email = readString("  Email         : ");
        double marks = readMarks("  Marks (0-100) : ");

        System.out.println("  -- Course Details -------------------------------");
        String courseCode = readString("  Course Code   : ");
        String courseName = readString("  Course Name   : ");
        int creditHours = readInt("  Credit Hours  : ");

        Course course = new Course(courseCode, courseName, creditHours);
        Student student = new Student(studentId, name, email, marks, course);

        manager.addStudent(student);
        System.out.println("  Student registered successfully!\n");
    }

    private static void searchStudentFlow(StudentManager manager) {
        System.out.println("\n  -- Search Student --------------------------------");
        int id = readInt("  Enter Student ID: ");
        Student found = manager.findById(id);

        if (found != null) {
            found.displayDetails();
        } else {
            System.out.println("  No student found with ID: " + id + "\n");
        }
    }

    private static String readString(String prompt) {
        String value = "";
        while (value.isEmpty()) {
            System.out.print(prompt);
            value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("  Input cannot be empty.");
            }
        }
        return value;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Enter a whole number.");
            }
        }
    }

    private static double readMarks(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(scanner.nextLine().trim());
                if (v >= 0 && v <= 100) return v;
                System.out.println("  Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("  Enter a valid number (e.g. 75.5).");
            }
        }
    }
}