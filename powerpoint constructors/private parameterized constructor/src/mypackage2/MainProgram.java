package mypackage2;

import mypackage1.Student;

public class MainProgram {
    public static void main(String[] args) {
        // Create Student object with public constructor
        Student s1 = new Student("Mahindra", 22, "Computer Science");

        // Display info
        s1.displayStudent();

        // Modify variables through setters
        s1.setName("Modified Name");
        s1.setAge(25);
        s1.setCourse("Data Science");

        System.out.println("\nAfter modifications:");
        s1.displayStudent();
    }
}
