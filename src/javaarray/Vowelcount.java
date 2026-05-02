package javaarray;

import java.util.Scanner;

public class Vowelcount {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s=sc.nextLine();
		
		Vowelcount ob=new Vowelcount();
		ob.countvowel(s);
	}
	
   public void countvowel(String s)
   {
       int c=0;
   char p;
   for (int i=0; i<s.length(); i++)
   {
	  p = s.charAt(i);
      
	   if(p == 'a' ||p == 'e' ||p == 'i' ||p == 'o' ||p == 'u'); 
	   {
  
		   c++;
		   
	   }
	}
	  
   System.out.println("vowel count:" +c);
	   }
   }



