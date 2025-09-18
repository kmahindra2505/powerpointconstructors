package mypackage1;

// Parent class
public class Person {
    public String name;
    public int age;

    // Private constructor: cannot be called outside this class
    private Person() {
        name = "Unknown Person";
        age = 0;
    }

    // Protected constructor: accessible by child classes
    protected Person(String defaultName, int defaultAge) {
        this.name = defaultName;
        this.age = defaultAge;
    }

    public void displayPerson() {
        System.out.println("Person -> Name: " + name + ", Age: " + age);
    }
}
