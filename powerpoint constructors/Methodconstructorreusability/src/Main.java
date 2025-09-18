class Student {
    String name;
    int age;

    // Constructor overloading (customizing creation)
    Student() {
        name = "Unknown";
        age = 0;
    }
    Student(String n) {
        name = n;
        age = 18; // default age
    }
    Student(String n, int a) {
        name = n;
        age = a;
    }

    // Method can be reused
    void updateAge(int newAge) {
        age = newAge;
    }

    void show() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        // Constructor customization
       Student s1 = new Student("Mahindra");
        //Student s1 = new Student();
        s1.show();

        // Method reusability
        s1.updateAge(22);
        s1.show();
        s1.updateAge(25); // can reuse again
        s1.show();
    }
}
