package controlstmts;

import java.util.Scanner;

public class Scannerprgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("enter a number");
		Scanner sc= new Scanner(System.in);
		int a =sc.nextInt();
		System.out.println("value of a=" +a);
		System.out.println("enter a name");
		String name=sc.next();
		System.out.println("name=" +name);
		
		System.out.println("enter a character");
		char c= sc.next().charAt(0);
		System.out.println("character=" +c);
	}

}
