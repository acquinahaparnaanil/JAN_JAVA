package accessmodifiers;

class Privateeg
{
	private int Digits = 10;
	
	private void display()
	{
		System.out.println("Digits =" + Digits);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Privateeg pvt = new Privateeg();
		pvt.display();
	}

}
