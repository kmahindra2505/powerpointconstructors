class Student {
    // Instance variables
    String name;
    int age;

    // === Default constructor ===
   private Student() {
        name = "Unknown";
        age = 0;
        System.out.println("Default constructor called");

    }


    // === Parameterized constructor ===

    // Method to display student details
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // === Main method in the same class ===
    public static void main(String[] args) {
        // Using default constructor
        Student s1 = new Student();
        s1.display();



    }
 //   Student s =new Student();
}
