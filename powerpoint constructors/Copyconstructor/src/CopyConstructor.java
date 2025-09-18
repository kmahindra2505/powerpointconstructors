public class CopyConstructor {

 int id;
  String  name;
 CopyConstructor(int i, String s){
     id=i;
     name=s;

 }
    CopyConstructor( CopyConstructor ct){
     id=ct.id;
     name=ct.name;

    }

void display()
{
    System.out.println(id +" "+name);

}public static void main(String args[]){
    CopyConstructor ct1= new CopyConstructor(1 ,"mahindra");
    CopyConstructor ct2= new CopyConstructor(ct1);
    ct1.display();
    ct2.display();

}};





