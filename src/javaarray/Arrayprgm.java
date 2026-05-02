package javaarray;

import java.util.Scanner;

public class Arrayprgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[]ar=new int[4];
		
		//ar[0] =10;
		//ar[1] =20;
		//ar[2] =30;
		//ar[3] =40;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter numbers");
		
		for(int i=0; i<4; i++)
		{
			ar[i]=sc.nextInt();
		}
        System.out.println("Enter numbers");
		for(int i=0; i<4; i++)
		{
			 System.out.println(ar[i]);
		}
	}

}
