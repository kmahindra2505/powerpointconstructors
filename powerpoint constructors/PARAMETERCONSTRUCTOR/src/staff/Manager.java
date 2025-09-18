package staff;



import company.Employee;

public class Manager extends Employee {
    private String department;

    // Parameterized constructor
    public Manager(String name, int age, String department) {
        super(name, age); // call parent constructor
        this.department = department;
        System.out.println("Manager constructor called");
    }

    @Override
    public void showDetails() {
        super.showDetails(); // show employee details
        System.out.println("Department: " + department);
    }
}
