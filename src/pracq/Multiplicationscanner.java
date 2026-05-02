package pracq;

import java.util.Scanner;

public class Multiplicationscanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a number"); 
		Scanner sc= new Scanner(System.in);
		int num =sc.nextInt();  
		
		for(int i=1; i<=10; i++)
		{
			System.out.println(i + "*" + num + "=" + (i*num));
		}
	}

}
