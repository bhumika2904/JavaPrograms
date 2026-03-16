import java.util.*;

// Student Class
class Student {
    private int id;
    private String name;
    private String course;
    private int mark1, mark2, mark3;

    // Constructor
    public Student(int id, String name, String course, int mark1, int mark2, int mark3) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public int getTotalMarks() {
        return mark1 + mark2 + mark3;
    }

    public String getGrade() {
        int avg = getTotalMarks() / 3;

        if (avg >= 80)
            return "A";
        else if (avg >= 60)
            return "B";
        else if (avg >= 40)
            return "C";
        else
            return "Fail";
    }
}

// Main Class
public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            try {
                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Search Student by ID");
                System.out.println("4. Delete Student by ID");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addStudent();
                        break;

                    case 2:
                        displayStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        deleteStudent();
                        break;

                    case 5:
                        System.out.println("Program Exited Successfully.");
                        return;

                    default:
                        System.out.println("Invalid Menu Choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.nextLine();
            }
        }
    }

    // Add Student
    static void addStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            for (Student s : students) {
                if (s.getId() == id) {
                    throw new Exception("Duplicate Student ID not allowed!");
                }
            }

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks for Subject 1: ");
            int m1 = sc.nextInt();

            System.out.print("Enter Marks for Subject 2: ");
            int m2 = sc.nextInt();

            System.out.print("Enter Marks for Subject 3: ");
            int m3 = sc.nextInt();

            if (m1 < 0 || m2 < 0 || m3 < 0)
                throw new ArithmeticException("Marks cannot be negative");

            Student student = new Student(id, name, course, m1, m2, m3);
            students.add(student);

            System.out.println("Student Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Display Students
    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\nID\tName\tCourse\tTotal Marks\tGrade");

        for (Student s : students) {
            System.out.println(
                    s.getId() + "\t" +
                    s.getName() + "\t" +
                    s.getCourse() + "\t" +
                    s.getTotalMarks() + "\t\t" +
                    s.getGrade());
        }
    }

    // Search Student
    static void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("\nStudent Found:");
                System.out.println("ID: " + s.getId());
                System.out.println("Name: " + s.getName());
                System.out.println("Course: " + s.getCourse());
                System.out.println("Total Marks: " + s.getTotalMarks());
                System.out.println("Grade: " + s.getGrade());
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Delete Student
    static void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        Iterator<Student> itr = students.iterator();

        while (itr.hasNext()) {
            Student s = itr.next();

            if (s.getId() == id) {
                itr.remove();
                System.out.println("Student deleted successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}
