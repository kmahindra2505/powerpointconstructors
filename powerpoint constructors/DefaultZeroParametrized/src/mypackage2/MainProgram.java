package mypackage2;

import mypackage1.Student;

public class MainProgram {
    public static void main(String[] args) {
        // ❌ Cannot do: Student s1 = new Student();
        // Default constructor is package-private → not accessible outside mypackage1

        // ✅ Workaround: Create a subclass inside mypackage2
        class MyStudent extends Student {
            MyStudent() {
                // Cannot call Student() explicitly because it's package-private
                // So we can't create directly in a different package
                // This will fail if attempted
            }
        }

        System.out.println("Cannot directly instantiate Student in another package with default constructor.");

        // Alternative: Stay in the same package (mypackage1) to create objects
        // This shows the limitation of default/package-private
    }
}
