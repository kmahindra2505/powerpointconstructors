// File: PrivateConstructorExample.java
public class PrivateConstructorExample {
    public String name;  // public variable

    // Private parameterized constructor
    private PrivateConstructorExample(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Name: " + name);
    }

    // Public static method to access private constructor
    public static PrivateConstructorExample createObject(String name) {

        return new PrivateConstructorExample(name);
    }

    public static void main(String[] args) {
        // Cannot use 'new' directly because constructor is private
        PrivateConstructorExample obj = PrivateConstructorExample.createObject("Mahindra");
        obj.display();
    }
}
