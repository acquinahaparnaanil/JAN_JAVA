package javaconstructor;

public class Studentdetails {
	int StdID;
	String StdName;
	String Stream;
	
	public Studentdetails(int StdID, String StdName, String Stream)
	{
		this.StdID=StdID;
		this.StdName=StdName;
		this.Stream=Stream;
	}
	
	public void display()
	{
		System.out.println("StdID ="+StdID);
		System.out.println("StdName ="+StdName);
		System.out.println("Stream ="+Stream);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Studentdetails StdID1= new Studentdetails(101,"Acquinah","BCom");
		StdID1.display();
		Studentdetails StdID2= new Studentdetails(102,"Anna","BCom");
		StdID2.display();
		Studentdetails StdID3= new Studentdetails(103,"Aradhna","BCom");
		StdID3.display();
		
	}

}
