package cse;
interface PersonActions {
 void displayDetails();
}
 class Person implements PersonActions {
 private String name;
 private int age;
 public Person(String name, int age) {
     this.name = name;
     this.age = age;
 }
 public void displaydetails()
 {
	 System.out.println("name:"+name);
	 System.out.println("age:"+age);
 }
 public String getName() {
     return name;
 }
 public int getAge() {
     return age;
 }
 @Override
 public void displayDetails() {
	// TODO Auto-generated method stub
	
 }
}
public class interface_eg {
 public static void main(String[] args) {
     Person p = new Person("Alice", 25);
     System.out.println("Initial Details:");
     p.displaydetails();
 }
}
