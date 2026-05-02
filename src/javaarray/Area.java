package javaarray;
import java.util.Scanner;
public class Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int l,b;
		Scanner sc=new Scanner(System.in);
		Area ob=new Area();
		ob.triangle();
		double area=ob.circle();
		System.out.println("Area of circle=" + area);
		System.out.println("Enter length of rectangle:");
		l=sc.nextInt();
		System.out.println("Enter length of rectangle:");
		b=sc.nextInt();
		ob.rectangle(l,b);
		int a;
		System.out.println("Enter side of sqaure:");
		a=sc.nextInt();
		area=ob.square(a);
		System.out.println("Area of square =" + area);
		
	}
	
	//area of triangle
	public void triangle()
	{
		double b,h,area;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter base of triangle:");
		b=sc.nextDouble();
		System.out.println("Enter height of triangle:");
		h=sc.nextDouble();
		area=0.5*b*h;
		System.out.println("Area of triangle=" + area);
	}
	
	//area of circle
	public double circle()
	{
		double r,area;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius of circle:");
		r=sc.nextDouble();
		area=3.14*r*r;
		return area;
	}
	

	//area of rectangle
		public void rectangle(int l, int b)
		{
			int area=l*b;
			System.out.println("Area of rectangle=" + area);
		}

		//area of circle
		public int square(int a)
		{
			int area=a*a;
			return area;
		}
}

