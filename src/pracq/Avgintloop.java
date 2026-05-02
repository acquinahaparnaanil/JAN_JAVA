package pracq;

import java.util.Scanner;

public class Avgintloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a number"); 
		Scanner sc= new Scanner(System.in);
		int num =sc.nextInt();  
				
		int sum = 0;
		for(int i=1; i<=10; i++)
		{
			sum = sum + num;	
			
		}
	   double avg = sum / 10.0;
	   System.out.println("Average =" + avg); 
	}

}
