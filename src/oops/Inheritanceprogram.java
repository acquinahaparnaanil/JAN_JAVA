package oops;

class Member
{
	String Name;
	int Age;
	int Phoneno;
	String Address;
	int Salary;
	
	public void details()
	{
		System.out.println("Name:=" +Name);
		System.out.println("Age:=" +Age);
		System.out.println("Phoneno:=" +Phoneno);
		System.out.println("Address:=" +Address);
		System.out.println("Salary:=" +Salary);
	}
}

class Employee extends Member
{
	String Specialization;
	public void employeedetails()
	{
		System.out.println("Specialization:=" +Specialization);
	}
}

class Manager extends Member
{
	String Department;

	public void managerdetails()
	{
		System.out.println("Department:=" +Department);
	}
}
public class Inheritanceprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee emp=new Employee();
		emp.Name ="Ann";
		emp.Age = 21;
		emp.Phoneno = 908472654;
		emp.Address ="Rose Valley Ekm";
		emp.Salary = 50000;
		emp.Specialization = "Software Testing";
		
		System.out.println("Employee Details");
		emp.details();
		emp.employeedetails();
		
		Manager mng=new Manager();
		mng.Name ="Sara";
		mng.Age = 22;
		mng.Phoneno = 908472667;
		mng.Address ="Swan Valley Ekm";
		mng.Salary = 50000;
		mng.Department = "HR";
		
		System.out.println("Manager Details");
		mng.details();
		mng.managerdetails();
	}

}
