public class ChildConstructor extends ParentConstructor {

    public ChildConstructor(String name) {
        super(name); // Call parent constructor
        System.out.println("Child constructor called: " + name);
    }
}