public class explicitdefaultconstructor {
    String name;
    int age;

    // Default constructor
    explicitdefaultconstructor() {
        name = "Unknown";
        age = 18;
        System.out.println("Default constructor called");
    }
}

 class Main {
    public static void main(String[] args) {
        explicitdefaultconstructor s1 = new explicitdefaultconstructor(); // constructor runs automatically
        System.out.println(s1.name + " " + s1.age);
    }
};
