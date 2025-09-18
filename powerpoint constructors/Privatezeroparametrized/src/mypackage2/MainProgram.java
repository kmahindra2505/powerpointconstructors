package mypackage2;

import mypackage1.Student;

public class MainProgram {
    public static void main(String[] args) {
        // Create Student object
        Student s1 = new Student();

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
//Key point:
//private Person() is inaccessible to subclasses.
//To allow inheritance, we provide a protected constructor that children can use.
//Student() is public → so we can create Student objects in other packages.

// super("Default Student", 18) calls the protected constructor of Person.

//We cannot directly call the private Person() constructor — only Person itself can use it.
//Private constructor in Person means → You cannot directly do new Person() anywhere (even in subclasses).
//To still support inheritance, we gave a protected constructor that children (Student) can call.
//The Student class provides a public constructor so code in another package (mypackage2) can still create objects.
//Variables are still public, so you can freely modify them like s1.name = "Mahindra";.