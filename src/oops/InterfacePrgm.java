package oops;

interface Toys
{
	public void toysMaterial();
	void toysRate();
}

class TeddyBear implements Toys
{
	
@Override
public void toysMaterial() {
	System.out.println("Teddy Bear Material");
	
}

@Override
public void toysRate() {
	System.out.println("Teddy Bear Rate");
	
   }
}

class Barbie implements Toys
{

	@Override
	public void toysMaterial() {
		System.out.println("Barbie Material");
		
	}

	@Override
	public void toysRate() {
		System.out.println("Barbie Rate");
		
	}
	
}
public class InterfacePrgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TeddyBear tb=new TeddyBear();
		tb.toysMaterial();
		tb.toysRate();
		
		Barbie bb=new Barbie();
		bb.toysMaterial();
		bb.toysRate();
	}

}

