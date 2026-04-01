import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        // Load saved data on startup
        manager.setStudents(FileHandler.loadFromFile());
        System.out.println("Welcome to Student Grade Management System!");

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Grade to Student");
            System.out.println("3. View All Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Save & Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter roll number: ");
                    try {
                        int roll = Integer.parseInt(sc.nextLine().trim());
                        manager.addStudent(name, roll);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid roll number!");
                    }
                    break;

                case 2:
                    System.out.print("Enter roll number: ");
                    try {
                        int roll = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter grade (0-100): ");
                        double grade = Double.parseDouble(sc.nextLine().trim());
                        manager.addGrade(roll, grade);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input!");
                    }
                    break;

                case 3:
                    manager.viewAll();
                    break;

                case 4:
                    System.out.print("Enter roll number to delete: ");
                    try {
                        int roll = Integer.parseInt(sc.nextLine().trim());
                        manager.deleteStudent(roll);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid roll number!");
                    }
                    break;

                case 5:
                    FileHandler.saveToFile(manager.getStudents());
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option! Choose 1-5.");
            }
        }
    }
}