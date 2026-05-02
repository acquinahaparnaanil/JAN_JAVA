package oops;

class Payment
{
	public void processpayment()
	{
		System.out.println("Cash Payment");
	}
}

class UPI extends Payment
{
	@Override
	public void processpayment()
	{
		System.out.println("Payment through UPI");
	}
}

class CreditCard extends Payment
{
	@Override
	public void processpayment()
	{
		System.out.println("Payment through Credit Card");
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Payment ob=new UPI();
		ob.processpayment();
		
		ob=new CreditCard();
		ob.processpayment();
	}

}
