import java.util.*;

class Student {
    private String name;
    private int rollNumber;
    private double marks;
    
    public Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }
    
    public String getName() {
        return name;
    }
    
    public int getRollNumber() {
        return rollNumber;
    }
    
    public double getMarks() {
        return marks;
    }
    
    @Override
    public String toString() {
        return String.format("Roll No: %d | Name: %-20s | Marks: %.2f", 
                           rollNumber, name, marks);
    }
}

public class StudentRecordManager {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    calculateAverage();
                    break;
                case 5:
                    displayTopper();
                    break;
                case 6:
                    running = false;
                    System.out.println("\n✓ Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("       STUDENT RECORD MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Roll Number");
        System.out.println("4. Calculate Average Marks");
        System.out.println("5. Display Topper");
        System.out.println("6. Exit");
        System.out.println("=".repeat(50));
    }
    
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("✗ Name cannot be empty!");
            return;
        }
        
        int rollNumber = getIntInput("Enter roll number: ");
        
        // Check for duplicate roll number
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                System.out.println("✗ Student with roll number " + rollNumber + " already exists!");
                return;
            }
        }
        
        double marks = getDoubleInput("Enter marks (0-100): ");
        
        if (marks < 0 || marks > 100) {
            System.out.println("✗ Marks must be between 0 and 100!");
            return;
        }
        
        Student student = new Student(name, rollNumber, marks);
        students.add(student);
        System.out.println("✓ Student added successfully!");
    }
    
    private static void viewAllStudents() {
        System.out.println("\n--- All Student Records ---");
        
        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }
        
        System.out.println("-".repeat(60));
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("-".repeat(60));
        System.out.println("Total Students: " + students.size());
    }
    
    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        
        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }
        
        int rollNumber = getIntInput("Enter roll number to search: ");
        
        boolean found = false;
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                System.out.println("\n✓ Student Found:");
                System.out.println("-".repeat(60));
                System.out.println(student);
                System.out.println("-".repeat(60));
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("✗ No student found with roll number: " + rollNumber);
        }
    }
    
    private static void calculateAverage() {
        System.out.println("\n--- Average Marks ---");
        
        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }
        
        double total = 0;
        for (Student student : students) {
            total += student.getMarks();
        }
        
        double average = total / students.size();
        System.out.println("Total Students: " + students.size());
        System.out.println("Total Marks: " + String.format("%.2f", total));
        System.out.println("Average Marks: " + String.format("%.2f", average));
    }
    
    private static void displayTopper() {
        System.out.println("\n--- Topper Information ---");
        
        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }
        
        Student topper = students.get(0);
        for (Student student : students) {
            if (student.getMarks() > topper.getMarks()) {
                topper = student;
            }
        }
        
        System.out.println("🏆 Topper of the class:");
        System.out.println("-".repeat(60));
        System.out.println(topper);
        System.out.println("-".repeat(60));
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
}