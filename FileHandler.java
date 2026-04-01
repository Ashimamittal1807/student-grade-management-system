import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "students.txt";

    // Save all students to file
    public static void saveToFile(ArrayList<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
            System.out.println("Data saved!");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Load students from file
    public static ArrayList<Student> loadFromFile() {
        ArrayList<Student> students = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return students; // No file yet, return empty

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 2) continue;

                int rollNo = Integer.parseInt(parts[0]);
                String name = parts[1];
                Student s = new Student(name, rollNo);

                // Load grades if any
                for (int i = 2; i < parts.length; i++) {
                    s.addGrade(Double.parseDouble(parts[i]));
                }
                students.add(s);
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
        return students;
    }
}
