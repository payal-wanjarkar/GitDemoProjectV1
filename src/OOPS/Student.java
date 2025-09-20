package OOPS;

//Student is a class - it is a blueprint of object s1 - it is user define blueprint for creating object
public class Student {
	
  int id;
  String name;
  
  public Student(int id, String name) {
	  this.id = id;
	  this.name=name;
  }
  
  public static void main(String args[]) {
	  Student s1 = new Student(10, "Payal"); //s1 is the object it is a instance of class it is real world entity that has state and behavior like id and name
	  
	 System.out.println(s1.id);
	 System.out.println(s1.name);
  }
}


