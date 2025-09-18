import staff.Manager;

public class AppMain {
    public static void main(String[] args) {
        Manager m1 = new Manager("Alice", 35, "IT");
        m1.showDetails();

        Manager m2 = new Manager("Bob", 40, "HR");
        m2.showDetails();
    }
}
