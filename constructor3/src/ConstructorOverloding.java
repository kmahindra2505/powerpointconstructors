
public class ConstructorOverloding {
    String name;
    int age;

    // 1. Default constructor (no parameters)
    ConstructorOverloding() {
        name = "Unknown";
        age = 0;
    }

    // 2. Constructor with one parameter
    ConstructorOverloding(String n) {
        name = n;
        age = 0;
    }

    // 3. Constructor with two parameters
    ConstructorOverloding(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Main1 {
    public static void main(String[] args) {
        ConstructorOverloding s1 = new ConstructorOverloding();                // Calls default constructor
        ConstructorOverloding s2 = new ConstructorOverloding("Mahindra");      // Calls 1-parameter constructor
        ConstructorOverloding s3 = new ConstructorOverloding("Karthik", 25);   // Calls 2-parameter constructor

        s1.display(); // Name: Unknown, Age: 0
        s2.display(); // Name: Mahindra, Age: 0
        s3.display(); // Name: Karthik, Age: 25
    }
}
