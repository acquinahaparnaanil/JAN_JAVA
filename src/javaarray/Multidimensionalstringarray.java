package javaarray;

import java.util.Scanner;

public class Multidimensionalstringarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter names");
		Scanner sc = new Scanner(System.in);
		
		String[][] a= new String [2][2];
		for(int i=0; i<2; i++)
		{
			for (int j=0; j<2; j++)
			{
				a[i][j] = sc.next();
				}
		}
		
		System.out.println("Enter names using for rach loop");
		for(String[] row : a)     //each row is an array
		{
			for(String name : row) //each element in row
			{
				System.out.println(name + "");		
			}
			System.out.println();
		}
	
	}

}
