package oops;

class Phone
{
	public void call()
	{
		System.out.println("call method");
	}
}

class Samsung extends Phone
{
	public void samsungmthd()
	{
		System.out.println("samsung method");
	}
}

class Iphone extends Phone
{
	public void iphonemthd()
	{
		System.out.println("Iphone method");
	}
}
public class HierarchicallevelInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Samsung ob=new Samsung();
		ob.call();
		ob.samsungmthd();
		
		Iphone ob1=new Iphone();
		ob1.call();
		ob1.iphonemthd();

	}

}
