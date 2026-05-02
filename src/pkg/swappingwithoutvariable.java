package pkg;

public class swappingwithoutvariable {

	public static void main(String[] args) {
		
		int a=20, b=10;
		a= a+b; //20+10=30
		b= a-b; //30-10=20
		a= a-b; //30-20=10
		System.out.println("after swapping value of a=" +a+ "value of b=" +b);
		
	}
}
