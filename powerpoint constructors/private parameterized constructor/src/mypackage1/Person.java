package mypackage1;

// Parent class
public class Person {
    // === Private variables ===
    private String name;
    private int age;

    // Public constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters and Setters for private variables
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void displayPerson() {
        System.out.println("Person -> Name: " + name + ", Age: " + age);
    }
}
