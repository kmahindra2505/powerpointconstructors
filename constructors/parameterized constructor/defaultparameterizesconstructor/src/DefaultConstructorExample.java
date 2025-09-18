// File: DefaultConstructorExample.java
class DefaultConstructorExample {
    public String name;  // public variable

    // Default (no modifier) parameterized constructor
    DefaultConstructorExample(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        // Can create object only within the same package
        DefaultConstructorExample obj = new DefaultConstructorExample("Mahindra");
        obj.display();
    }
}
