package mypackage2;

import mypackage1.Student;

public class MainProgram {
    public static void main(String[] args) {
        // Protected constructor: cannot be called directly in a different package
        // Solution: create a subclass inside this package
        class MyStudent extends Student {
            public MyStudent() {
                super();  // optional here, same as default behavior
            }
        }

        Student s1 = new MyStudent();

        System.out.println("=== Default Values ===");
        s1.displayPerson();
        s1.displayStudent();

        // Modify public variables directly
        s1.name = "Mahindra";
        s1.age = 22;
        s1.course = "Computer Science";

        System.out.println("\n=== After Modification ===");
        s1.displayPerson();
        s1.displayStudent();
    }
}
   //Public constructor → accessible anywhere.

     //   Private constructor → accessible only inside class, use factory methods to create objects.

       // Protected constructor → accessible in same package and subclasses.

        //super() → optional if calling parent no-arg constructor, required for parameterized parent constructors.

      //  Public variables → can be modified directly from anywhere.