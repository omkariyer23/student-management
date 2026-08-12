package com.studentmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    static ArrayList<String> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    deleteStudent();
                    break;

                case 4:
                    searchStudent();
                    break;

                case 5:
    System.out.println("Exiting...");
    break;
        

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        scanner.close();
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        students.add(name);

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        System.out.println("\n--- Student List ---");

        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (int i = 0; i < students.size(); i++) {
                System.out.println((i + 1) + ". " + students.get(i));
            }
        }
    }

    static void deleteStudent() {
        viewStudents();

        if (!students.isEmpty()) {
            System.out.print("Enter student number to delete: ");
            int number = scanner.nextInt();
            scanner.nextLine();

            if (number >= 1 && number <= students.size()) {
                students.remove(number - 1);
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Invalid student number!");
            }
        }
    }
    static void searchStudent() {
    System.out.print("Enter student name to search: ");
    String name = scanner.nextLine();

    if (students.contains(name)) {
        System.out.println("Student found: " + name);
    } else {
        System.out.println("Student not found.");
    }
}
}