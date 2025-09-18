public class implicitDefaultConstructor {

    String name;
    int age;
    // No constructor defined
}
class Main {
    public static void main(String[] args) {
        implicitDefaultConstructor s1 = new implicitDefaultConstructor();  // Java provides default constructor
        System.out.println(s1.name); // null (default for String)
        System.out.println(s1.age);  // 0 (default for int)
    }
};
