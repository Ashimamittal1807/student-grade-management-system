import java.util.ArrayList;

public class GradeManager {
    private ArrayList<Student> students;

    public GradeManager() {
        students = new ArrayList<>();
    }

    // Add new student
    public void addStudent(String name, int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                System.out.println("Error: Roll No " + rollNo + " already exists!");
                return;
            }
        }
        students.add(new Student(name, rollNo));
        System.out.println("Student added successfully!");
    }

    // Add grade to existing student
    public void addGrade(int rollNo, double grade) {
        Student s = findStudent(rollNo);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade! Enter between 0 and 100.");
            return;
        }
        s.addGrade(grade);
        System.out.println("Grade added!");
    }

    // Delete student
    public void deleteStudent(int rollNo) {
        Student s = findStudent(rollNo);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
        students.remove(s);
        System.out.println("Student deleted!");
    }

    // View all students
    public void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Find student by roll number
    public Student findStudent(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) return s;
        }
        return null;
    }

    // Getter for file saving
    public ArrayList<Student> getStudents() { return students; }

    // Load students from file
    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }
}