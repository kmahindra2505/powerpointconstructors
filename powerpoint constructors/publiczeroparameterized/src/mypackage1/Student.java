package mypackage1;

// Student inherits Person
public class Student extends Person {
    public String course;   // new variable in subclass

    // Public no-arg constructor
    public Student() {
        // Parent constructor automatically runs first
       // super();
        course = "Not Assigned";
    }

    // Method specific to Student
    public void displayStudent() {
        // Can access name and age from Person since they are public
        System.out.println("Student -> Name: " + name + ", Age: " + age + ", Course: " + course);
    }
}
