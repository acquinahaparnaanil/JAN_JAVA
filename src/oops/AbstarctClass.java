package oops;

abstract class Bike
{
	abstract public void speedLimit();
	public void bikeColor()
	{
		System.out.println("Black");
	}
}

class Honda extends Bike
{
	@Override
	public void speedLimit() {
		System.out.println("Speed Limit of Honda");
		
	}
}

public class AbstarctClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Honda ob=new Honda();
		ob.speedLimit();
		ob.bikeColor();
	}

}

