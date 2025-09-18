package mypackage1;

// Parent class
public class Person {
    public String name;
    public int age;

    // === Default (package-private) constructor ===
    Person() {
        name = "Default Person";
        age = 0;
    }

    public void displayPerson() {
        System.out.println("Person -> Name: " + name + ", Age: " + age);
    }
}
