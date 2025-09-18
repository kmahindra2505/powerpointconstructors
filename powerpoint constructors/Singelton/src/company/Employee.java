package company;

import util.Logger;

public class Employee {
    protected String name;
    protected int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;

        // Log using Singleton
        Logger.getInstance().log("Employee created: " + name);
    }

    public void showDetails() {
        Logger.getInstance().log("Showing Employee details");
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
