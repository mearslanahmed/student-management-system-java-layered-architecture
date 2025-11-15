package UserInterface;

import java.util.List;
import java.util.Scanner;

import DataLayer.Student;
import ManagementLayer.Operations;

/**
 * Console-based UI. This class only communicates with ManagementLayer.Operations.
 */
public class Main {
    private static Operations ops = new Operations();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Student Management System (Layered Architecture)");
        boolean exit = false;
        while (!exit) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleAddStudent();
                    break;
                case "2":
                    handleViewStudent();
                    break;
                case "3":
                    handleSearchStudent();
                    break;
                case "4":
                    handleViewAllStudents();
                    break;
                case "5":
                    exit = true;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("====================================");
        System.out.println("1. Add Student");
        System.out.println("2. View Student by ID");
        System.out.println("3. Search Students by Name");
        System.out.println("4. View All Students");
        System.out.println("5. Exit");
        System.out.println("====================================");
    }

    private static void handleAddStudent() {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student major: ");
        String major = scanner.nextLine();

        boolean added = ops.addStudent(id, name, major);
        if (added) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student. Possible duplicate ID or invalid input.");
        }
    }

    private static void handleViewStudent() {
        System.out.print("Enter student ID to view: ");
        String id = scanner.nextLine();
        Student s = ops.viewStudentById(id);
        if (s != null) {
            System.out.println("Student found: " + s);
        } else {
            System.out.println("No student found with ID: " + id);
        }
    }

    private static void handleSearchStudent() {
        System.out.print("Enter name (or part of name) to search: ");
        String name = scanner.nextLine();
        List<Student> results = ops.searchStudentsByName(name);
        if (results.isEmpty()) {
            System.out.println("No students matched the search.");
        } else {
            System.out.println("Search results:");
            for (Student s : results) {
                System.out.println(s);
            }
        }
    }

    private static void handleViewAllStudents() {
        List<Student> all = ops.viewAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        System.out.println("All students:");
        for (Student s : all) {
            System.out.println(s);
        }
    }
}
