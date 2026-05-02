package pracq;

import java.util.Scanner;

public class countposnegzeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a 3 digit number"); 
		Scanner sc= new Scanner(System.in);
		int num =sc.nextInt();  
		
		int pos=0, neg=0, zero=0;
		
		char ch;
		
		do
		{
			if(num>0)
				pos++;
			else if(num<0)
				neg++;
			else
				zero++;
			
			System.out.println("Do you want to continue? y/n");
            ch = sc.next().charAt(0);
		}
		while(ch=='y');
		
		System.out.println("Positive =" + pos);
		System.out.println("Negative =" + neg);
		System.out.println("Zero =" + zero);
	}

}
