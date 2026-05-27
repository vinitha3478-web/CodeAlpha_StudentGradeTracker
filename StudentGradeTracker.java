import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Double> grades = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Summary Report");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            
            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> viewStudents();
                case 3 -> summaryReport();
                case 4 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        
        sc.close();
    }
    
    static void addStudent(Scanner sc) {
        System.out.print("Enter student name: ");
        String name = sc.next();
        System.out.print("Enter grade (0-100): ");
        double grade = sc.nextDouble();
        
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade! Must be 0-100.");
            return;
        }
        
        names.add(name);
        grades.add(grade);
        System.out.println("Student added successfully!");
    }
    
    static void viewStudents() {
        if (names.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (int i = 0; i < names.size(); i++) {
            System.out.printf("%-15s | Grade: %.2f | %s%n",
                names.get(i), grades.get(i), getLetterGrade(grades.get(i)));
        }
    }
    
    static void summaryReport() {
        if (grades.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        
        double sum = 0, highest = grades.get(0), lowest = grades.get(0);
        String topStudent = names.get(0), lowStudent = names.get(0);
        
        for (int i = 0; i < grades.size(); i++) {
            double g = grades.get(i);
            sum += g;
            if (g > highest) { highest = g; topStudent = names.get(i); }
            if (g < lowest)  { lowest = g;  lowStudent = names.get(i); }
        }
        
        System.out.println("\n===== Summary Report =====");
        System.out.printf("Total Students : %d%n", grades.size());
        System.out.printf("Average Score  : %.2f%n", sum / grades.size());
        System.out.printf("Highest Score  : %.2f (%s)%n", highest, topStudent);
        System.out.printf("Lowest Score   : %.2f (%s)%n", lowest, lowStudent);
    }
    
    static String getLetterGrade(double g) {
        if (g >= 90) return "A";
        if (g >= 80) return "B";
        if (g >= 70) return "C";
        if (g >= 60) return "D";
        return "F";
    }
}