package controlstmts;

import java.util.Scanner;

public class scanneradd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		System.out.println("Enter 2 number"); 
		Scanner sc= new Scanner(System.in);
		int a =sc.nextInt();                         
		int b =sc.nextInt();
		 int sum = a+b;
		System.out.println("Sum=" +sum);
	}

}
