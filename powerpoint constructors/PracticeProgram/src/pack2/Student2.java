package pack2;

import pack1.Student1;
public class  Student2 {
String dept;
    Student2(String dept){
      super();
      this.dept=dept;
    }
    public static void main(String[] args) {
        Student1 w = new Student1();
        Student2 w2 = new Student2("ece");
        w.name = "mahindra";
        w.age = 22;
        System.out.println("mynameis " + w.name + "myage is" + w.age  +"mydeptis " +w2.dept );

    }
};