package oops;

class Person
{
	String Name;
	int Age;
	
	public void persondetails(String n, int a)
	{  
		Name= n;
	    Age = a;
		System.out.println("Name:" +Name);
		System.out.println("Age:" +Age);
	}
}

class Student extends Person
{
	int Student_ID;
	
	public void studentdetails(int Student_ID)
	{
		this.Student_ID = Student_ID;
	
  }
	public void display_student() {
		System.out.println("Student_ID:" +Student_ID);
	}
}

public class SingleInheritancePracQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student std=new Student();
		std.persondetails("Alma", 21);
		std.studentdetails(101);
		
		std.display_student();
	}

}
