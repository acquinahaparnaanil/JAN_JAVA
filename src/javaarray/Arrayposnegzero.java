package javaarray;

import java.util.Scanner;

public class Arrayposnegzero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[]ar = new int[10];             //to store numbers
		int count = 0;
		char ch;
		 Scanner sc = new Scanner(System.in);

	        do {
	            System.out.println("Enter a number");
	            ar[count] = sc.nextInt();
	            count++;

	            System.out.println("Do you want to continue? (y/n)");
	            ch = sc.next().charAt(0);

	        } while(ch == 'y' || ch == 'Y');

	        int pos = 0, neg = 0, zero = 0;

	        for(int i = 0; i < count; i++)
	        {
	            if(ar[i] > 0)
	                pos++;
	            else if(ar[i] < 0)
	                neg++;
	            else
	                zero++;
	        }

	        System.out.println("Positive numbers = " + pos);
	        System.out.println("Negative numbers = " + neg);
	        System.out.println("Zero numbers = " + zero);
	}

}
