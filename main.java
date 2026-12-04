/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SaifAlden.Walid
 */

import java.util.Scanner;

public class main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        
        int size;

        do {
            System.out.print("Enter number of students: ");
            size = input.nextInt();

            if (size <= 0) {
                System.out.println("Please enter a positive number!");
            }

        } while (size <= 0);

       
        Student[] students = new Student[size];

    
        for (int i = 0; i < students.length; i++) {

            System.out.println("\nEnter information for Student " + (i + 1));

            int id;

       
            do {
                System.out.print("Enter Student ID: ");
                id = input.nextInt();

                if (isIdUsed(students, i, id)) {
                    System.out.println("This ID already exists! Try another ID.");
                }

            } while (isIdUsed(students, i, id));

            input.nextLine();

            System.out.print("Enter Student Name: ");
            String name = input.nextLine();

       
            double math;

            do {
                System.out.print("Enter Math Grade: ");
                math = input.nextDouble();

                if (math < 0 || math > 100) {
                    System.out.println("Grade must be between 0 and 100!");
                }

            } while (math < 0 || math > 100);

         
            double science;

            do {
                System.out.print("Enter Science Grade: ");
                science = input.nextDouble();

                if (science < 0 || science > 100) {
                    System.out.println("Grade must be between 0 and 100!");
                }

            } while (science < 0 || science > 100);

          
            students[i] = new Student(id, name, math, science);
        }

      
        int choice;

        do {
            showMenu();

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1 -> displayAll(students);

                case 2 -> searchStudent(students);

                case 3 -> updateGrades(students);

                case 4 -> highestAverage(students);

                case 5 -> displayPassed(students);

                case 6 -> displayTotals(students);

                case 0 -> System.out.println("Program ended. Goodbye!");

                default -> System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }

   
    public static boolean isIdUsed(Student[] students, int currentIndex, int id) {

        for (int i = 0; i < currentIndex; i++) {

            if (students[i].getId() == id) {
                return true;
            }
        }

        return false;
    }

 
    public static void showMenu() {

      
        System.out.println("1. Display All Students");
        System.out.println("2. Search Student by ID");
        System.out.println("3. Update Student Grades");
        System.out.println("4. Highest Average");
        System.out.println("5. Display Passed Students");
        System.out.println("6. Pass/Fail Totals");
        System.out.println("0. Exit");
        
    }


    public static void displayAll(Student[] students) {

        System.out.println("\nTotal Registered Students: "
                + Student.getStudentCount());

        for (Student student : students) {
            student.displayInfo();
        }
    }


    public static void searchStudent(Student[] students) {

        System.out.print("Enter Student ID to search: ");
        int id = input.nextInt();

        for (Student student : students) {
            if (student.getId() == id) {
                student.displayInfo();
                return;
            }
        }

        System.out.println("Student not found.");
    }


    public static void updateGrades(Student[] students) {

        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        for (Student student : students) {
            if (student.getId() == id) {
                double math;
                double science;
                do {
                    System.out.print("Enter new Math Grade: ");
                    math = input.nextDouble();

                    if (math < 0 || math > 100) {
                        System.out.println("Invalid grade! Try again.");
                    }

                } while (math < 0 || math > 100);
                do {
                    System.out.print("Enter new Science Grade: ");
                    science = input.nextDouble();

                    if (science < 0 || science > 100) {
                        System.out.println("Invalid grade! Try again.");
                    }

                } while (science < 0 || science > 100);
                student.setMathGrade(math);
                student.setScienceGrade(science);
                System.out.println("Grades updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

 
    public static void highestAverage(Student[] students) {

        Student highest = students[0];

        for (int i = 1; i < students.length; i++) {

            if (students[i].getAverage() > highest.getAverage()) {
                highest = students[i];
            }
        }

        System.out.println("\nStudent with Highest Average:");
        highest.displayInfo();
    }

   
    public static void displayPassed(Student[] students) {

        boolean found = false;

        for (Student student : students) {
            if (student.getAverage() >= 60) {
                student.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students passed.");
        }
    }


    public static void displayTotals(Student[] students) {

        int passed = 0;
        int failed = 0;

        for (Student student : students) {
            if (student.getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Passed Students: " + passed);
        System.out.println("Failed Students: " + failed);
    }
}
