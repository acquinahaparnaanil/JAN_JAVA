package pracq;

import java.util.Scanner;

public class Sumevenodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a number"); 
		Scanner sc= new Scanner(System.in);
		int num =sc.nextInt();  
		
		int even=0, odd=0;
		for(int i=1; i<=5; i++)
		{
			if(num%2==0)
				even=even + num;
			else
				odd = odd +num;
			
		}
		System.out.println("Even sum =" + even);
		System.out.println("Odd sum =" + odd);
	}

}
