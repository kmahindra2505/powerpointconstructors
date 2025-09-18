package staff;

import company.Employee;
import util.Logger;

public class Manager extends Employee {
    private String department;

    public Manager(String name, int age, String department) {
        super(name, age);
        this.department = department;

        Logger.getInstance().log("Manager created in " + department + " dept");
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Department: " + department);
    }
}
