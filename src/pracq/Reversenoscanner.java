package pracq;

import java.util.Scanner;

public class Reversenoscanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a number");
		Scanner sc= new Scanner(System.in);
		
		int num =sc.nextInt();
		int rev =0;
		
		while(num > 0)
		{
			int digit = num % 10;       //345%10=5 //34%10=4  //3%10=3
			rev = rev * 10 + digit;     //5   //50+4=54    //54*10+3=543
			num = num / 10;             //345/10=34    //34/10=3    //3/10=0
			}
		System.out.println("reverse=" +rev);
	}

}
