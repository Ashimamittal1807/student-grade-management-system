import java.util.ArrayList;

public class Student {
    private String name;
    private int rollNo;
    private ArrayList<Double> grades;

    // Constructor
    public Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
        this.grades = new ArrayList<>();
    }

    // Add a grade
    public void addGrade(double grade) {
        grades.add(grade);
    }

    // Calculate average
    public double getAverage() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.size();
    }

    // Getters
    public String getName() { return name; }
    public int getRollNo() { return rollNo; }
    public ArrayList<Double> getGrades() { return grades; }

    // For saving to file
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append(rollNo).append(",").append(name);
        for (double g : grades) {
            sb.append(",").append(g);
        }
        return sb.toString();
    }

    // For displaying
    public String toString() {
        return "Roll No: " + rollNo +
               " | Name: " + name +
               " | Grades: " + grades +
               " | Average: " + String.format("%.2f", getAverage());
    }
}