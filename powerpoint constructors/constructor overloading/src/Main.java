class Student {
    String name;
    int age;

    // Constructor 1: No parameters
    Student() {
        name = "Unknown";
        age = 0;
    }

    // Constructor 2: One parameter
    Student(String n) {
        name = n;
        age = 0;
    }

    // Constructor 3: Two parameters
    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Alice");
        Student s3 = new Student("Bob", 20);

        s1.display();  // Name: Unknown, Age: 0
        s2.display();  // Name: Alice, Age: 0
        s3.display();  // Name: Bob, Age: 20
    }
}
