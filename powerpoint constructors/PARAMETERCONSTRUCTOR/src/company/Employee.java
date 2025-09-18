package company;

public class Employee {
    protected String name;
    protected int age;

    // Parameterized constructor
    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Employee constructor called");
    }

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
