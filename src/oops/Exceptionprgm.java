package oops;

import java.io.FileNotFoundException;
import java.io.FileInputStream;

public class Exceptionprgm {

	
	public static void main(String[] args) throws FileNotFoundException{
	
		FileInputStream ob=new FileInputStream("E://Book1.xlsx");
		
		
		// TODO Auto-generated method stub

		try {
			int a=45, b=0;
			int c=a/b;
			System.out.println(c);
		} catch (Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println("Arithmetic exception");
		}
		
		System.out.println("end");


	try {
	
	String s=null;
	System.out.println(s.length());
    } catch (Exception e)
{
    	System.out.println("null pointer exception");
}
	System.out.println("handled");
	}
}
