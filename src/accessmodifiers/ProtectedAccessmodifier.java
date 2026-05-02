package accessmodifiers;

class Protected
{
	protected int digit = 40;
	protected void display()
	
	{
		System.out.println("Protected number" + digit);
		
	}
}

class Child extends Protected
{
public class ProtectedAccessmodifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Child obj = new Child();
        obj.display();
	}
  }
}
