// Class Temp with two constructors
class Temp {
    // Default constructor (no parameters)
    Temp() {
        // First statement: calls parameterized constructor
        this(5);
        System.out.println("Default constructor called");
    }

    // Parameterized constructor
    Temp(int value) {
        System.out.println("Parameterized constructor called with value: " + value);
    }
}

// Main class to run the program
public class Main {
    public static void main(String[] args) {
        // Creating an object of Temp
        Temp t = new Temp();
       // Temp t2 = new Temp(10);
    }
}
