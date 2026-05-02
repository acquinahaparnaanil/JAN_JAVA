package javaarray;

import java.util.Scanner;

public class Stringarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		String[]ar={"Acquinah","Avaneeth","Devdath","Gouri"};
		
		//ar[0] =Acquinah;
		//ar[1] =Avaneeth;
		//ar[2] =Devdath;
		//ar[3] =Gouri;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter names");
		
		for(int i=0; i<4; i++)
		{
			ar[i]=sc.next();
		}
        System.out.println("Enter names");
		for(int i=0; i<4; i++)
		{
			 System.out.println(ar[i]);
			 
			 // for(int i=0;i<4;i++)
			// {
			//	 System.out.println(ar[i]);
			 //}
			 
	//For each loop
			 System.out.println("Names using for-each loop");
		     for(String v:ar)
		{
			System.out.println(v);
			 }
	}

	}
}
