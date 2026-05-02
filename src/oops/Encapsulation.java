package oops;

class EmpDetails
{
	private int empID;
	private String empName;
	public int getEmpID() {
		return empID;
	}
	public void setEmpID(int empID) {
		this.empID = empID;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	
}
public class Encapsulation {

	public static void main(String[] args) {
		EmpDetails ob = new EmpDetails();
		ob.setEmpID(101);
		ob.setEmpName("Amanta");
		System.out.println(ob.getEmpID());
		System.out.println(ob.getEmpName());
	}

}
