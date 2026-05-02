package controlstmts;

public class student {
	
	int ID;
	String Name;
	String Qualification;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		student st1= new student();
		System.out.println(st1.ID);
		st1.ID=101;
		st1.Name="Aleena";
		st1.Qualification="BCom";
		System.out.println(st1.ID);
		System.out.println(st1.Name);
	}

}
