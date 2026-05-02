package accessmodifiers;

class Default
{
	int digit = 30;
		void display()
		{
			System.out.println("Default digit" + digit);
		}
	}
public class DefaultAccessmodifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Default def= new Default();
		def.display();
	}

}
