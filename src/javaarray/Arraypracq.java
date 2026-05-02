package javaarray;

import java.util.Scanner;

public class Arraypracq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="java language";
		String s1="Java 3.0";
		String s2="Testing Training Center";
		String s3="Hello world";
		String s5="Hello welcome to luminar";
		
		//endswith()
		System.out.println(s.endsWith("language"));
		
		//length()
	    int count = s.length();
		System.out.println("Total characters =" + count);
		
		//substring()
		System.out.println(s1.substring(0,4)+" Tutorial " + s1.substring(5,8));
		
		//split()
		String[] words = s2.split(" ");

	     for(int i = words.length - 1; i>= 0; i--)
	        {
	            System.out.println(words[i] + " ");
	        }

	        //replace
	        System.out.println(s3.replace("Hello", "Hi"));
	        
	        //CharAt
	        Scanner sc=new Scanner(System.in);
			System.out.println("Enter a string:");
			
			String s4 = sc.nextLine();
	        String rev = "";
	        
	        for(int i = s4.length() -1; i >=0; i--)
	        {
	        	rev = rev+s4.charAt(i);
	        }
	        System.out.println("reverse=" +rev);
	        
	        if(s4.equals(rev))
	        	 System.out.println("Paliandrome");
	        else
	        	 System.out.println("Not Paliandrome");
	        
	      //charAt()
	        Scanner sc1 =new Scanner(System.in);
			System.out.println("Enter a character:");
			char ch= sc.next().charAt(0);
			
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
				 System.out.println("Vowel");
			else
				 System.out.println("Not a Vowel");
			
			//max
			int[] arr= {10,20,30,40,50};
			int max = arr[0];
			
			for(int i= 1; i<arr.length; i++)
			{
				if(arr[i]> max)
					max= arr[i];
			}
			System.out.println("Largest=" + max);
	       
			//equals
			if(s1.equals(s2))
				System.out.println("Strings are equal");
			else
				System.out.println("Strings are not equal");
			
			//split()
			String[] ct = s5.split(" ");
			System.out.println("Total words=" + ct.length);
	}
}
	
	

