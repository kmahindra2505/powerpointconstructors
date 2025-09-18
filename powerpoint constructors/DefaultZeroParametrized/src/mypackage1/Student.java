package mypackage1;

// Child class extends Person
public class Student extends Person {
    public String course;

    // Default constructor
    Student() {
        // Java automatically calls parent default constructor
        course = "Default Course";
    }

    public void displayStudent() {
        System.out.println("Student -> Name: " + name + ", Age: " + age + ", Course: " + course);
    }
}
