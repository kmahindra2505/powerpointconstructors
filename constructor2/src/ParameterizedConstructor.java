public class ParameterizedConstructor {
    String color;
    int speed;

    // Parameterized constructor
    ParameterizedConstructor(String c, int s) {
        color = c;
        speed = s;
    }

    void display() {
        System.out.println("Color: " + color + ", Speed: " + speed);
    }
}

class Main {
    public static void main(String[] args) {
        // Creating objects with different values
        ParameterizedConstructor car1 = new ParameterizedConstructor("Red", 100);
        ParameterizedConstructor car2 = new ParameterizedConstructor("Blue", 150);

        car1.display(); // Output: Color: Red, Speed: 100
        car2.display(); // Output: Color: Blue, Speed: 150
    }
};
