package mypackage2;

import mypackage1.Student;

public class MainProgram {
    public static void main(String[] args) {
        // Create Student object using no-arg constructor
        Student s1 = new Student();

        // Default values from Person + Student
        System.out.println("=== Default Values ===");
        s1.displayPerson();
        s1.displayStudent();

        // Modify public variables directly
        s1.name = "Mahindra";
        s1.age = 22;
        s1.course = "Computer Science";

        System.out.println("\n=== After Modification ===");
        s1.displayPerson();
        s1.displayStudent();
    }
}
//Because the constructor is public, you can do new Student() in another package.
//
//Because the variables are public, you can directly access/modify them like s1.name = "Mahindra";.
