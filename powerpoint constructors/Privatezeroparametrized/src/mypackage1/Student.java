package mypackage1;

// Child class extends Person
public class Student extends Person {
    public String course;

    // Public constructor, but it calls the protected parent constructor
    public Student() {
        super("Default Student", 18); // calls Person(String, int)
        course = "Not Assigned";
    }

    public void displayStudent() {
        System.out.println("Student -> Name: " + name + ", Age: " + age + ", Course: " + course);
    }
}
