package mypackage1;

// Child class extends Person
public class Student extends Person {
    // Private variable
    private String course;

    // Public constructor (calls parent public constructor)
    public Student(String name, int age, String course) {
        super(name, age);   // calls Person(String, int)
        this.course = course;
    }

    // Getter and Setter for private variable
    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void displayStudent() {
        // Use parent's getters since variables are private
        System.out.println("Student -> Name: " + getName() + ", Age: " + getAge() + ", Course: " + course);
    }
}
