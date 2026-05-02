package accessmodifiers;

class Public
{
	public int digit = 20;
	public void display()
	{
		System.out.println("Public no:" +digit);
	}
}
public class PublicAccessmodifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Public pub=new Public();
		pub.display();
	}

}
