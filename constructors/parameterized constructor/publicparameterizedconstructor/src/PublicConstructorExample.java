// File: PublicConstructorExample.java
public class PublicConstructorExample {
    public String name;  // public variable

    // Public parameterized constructor
    public PublicConstructorExample(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        // Can create object from anywhere
        PublicConstructorExample obj = new PublicConstructorExample("Mahindra");
        obj.display();
    }
}
