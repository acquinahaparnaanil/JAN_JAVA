package oops;

 class Parent
{
	int a;
	public void parentmthd()
	{
		System.out.println("Parentmethod");
	}
}

class Child extends Parent
{
	int b;
	public void childmthd()
	{
		System.out.println("Childmethod");
	}
}



public class SinglelevelInheritance {
	
	public static void main(String[] args) {
		
Child ob1=new Child();
ob1.childmthd();
ob1.parentmthd();
System.out.println(ob1.a=101);
System.out.println(ob1.b=20);
	}

}
