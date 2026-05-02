package javaarray;

public class Methodprgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Methodprgm ob=new Methodprgm();
		ob.add();
		int s=ob.sub();
		System.out.println("sub="+s);
		ob.mul(20,2);
		System.out.println("div="+ob.div(20,2));
	}
        
	//1.Method without returntype and without parameter
	public void add()
	{
		int a=23, b=45, c;
		c=a+b;
		System.out.println("Sum="+c);
	}
	//2.Method with returntype and without parameter
	public int sub()
	{
		int a=45, b=20, c;
		c=a-b;
		return c;
	}
	//3.Method without returntype and with parameter
		public void mul(int a, int b)
		{
			int c=a*b;
			System.out.println("mul="+c);
	}
    //4.Method with returntype and with parameter
		public double div(double a, double b)
		{
			double c=a/b;
			return c;
		}
	
	
}
