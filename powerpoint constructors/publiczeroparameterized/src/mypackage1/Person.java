package mypackage1;

// Base class (Parent)
public class Person {
    public String name;   // public variable
    public int age;       // public variable

    // Public no-argument constructor
    public Person() {
        name = "Unknown Person";
        age = 0;
    }

    public void displayPerson() {

        System.out.println("Person -> Name: " + name + ", Age: " + age);
    }
}
