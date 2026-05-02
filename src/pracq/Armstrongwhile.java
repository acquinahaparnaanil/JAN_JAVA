package pracq;

import java.util.Scanner;

public class Armstrongwhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a 3 digit number"); 
		Scanner sc= new Scanner(System.in);
		int num =sc.nextInt();  
		
		int temp=num;		
		int sum = 0;
		
		while(num!=0)
		{
			int digit = num%10;
			sum = sum + (digit*digit*digit);
			num = num/10;
		}
		if(sum==temp)
			System.out.println("Armstrong number");
		else
			System.out.println("Not a Armstrong number");
	}

}
