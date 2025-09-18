package mypackage1;

// Child class extends Person
public class Student extends Person {
    public String course;

    // Protected constructor (no super call)
    protected Student() {
        // Java automatically calls the no-arg constructor of Person
        course = "Not Assigned";
    }

    public void displayStudent() {
        System.out.println("Student -> Name: " + name + ", Age: " + age + ", Course: " + course);
    }
}

