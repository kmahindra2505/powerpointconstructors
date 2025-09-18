package mypackage2;

import mypackage1.Person;

public class MainApp {
    public static void main(String[] args) {
        // ✅ Works fine, even though constructor is private
        Person p = Person.createPerson("Alice", 25);

        System.out.println(p.getName() + " is " + p.getAge() + " years old.");
    }
}

