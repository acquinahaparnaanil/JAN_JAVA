package oops;

interface BasicAnimal
{
	 void eat();
	 void sleep();
}

class Monkey
{
	public void jump()
	{
		System.out.println("monkey can jump");
	}
	
	public void bite()
	{
		System.out.println("bite");
	}
}

class Human extends Monkey implements BasicAnimal
{
	@Override
	public void eat() 
	{
		System.out.println("eat");
	}
	
	@Override
	public void sleep() 
	{
		System.out.println("sleep");
	}
}

public class InheritanceInterface {

	public static void main(String[] args) {
		Human ob=new Human();
		ob.bite();
		ob.eat();
		ob.jump();
		ob.sleep();

	}

}
