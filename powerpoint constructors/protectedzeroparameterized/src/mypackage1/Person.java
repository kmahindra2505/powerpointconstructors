package mypackage1;

// Parent class
public class Person {
    public String name;
    public int age;

    // Protected no-arg constructor
    protected Person() {
        name = "Unknown Person";
        age = 0;
    }

    public void displayPerson() {
        System.out.println("Person -> Name: " + name + ", Age: " + age);
    }
}

