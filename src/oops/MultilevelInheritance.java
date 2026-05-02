package oops;

class Animal
{
	public void animalmthd()
	{
		System.out.println("Animals");
	}
}

class Dog extends Animal
{
	public void dogmthd()
	{
		System.out.println("Dog");
	}
}

class Puppy extends Dog
{
	public void puppymthd()
	{
		System.out.println("Puppy");
	}
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Puppy ob=new Puppy();
		ob.animalmthd();
		ob.dogmthd();
		ob.puppymthd();
		
	}

}
