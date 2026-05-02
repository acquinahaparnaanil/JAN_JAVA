package oops;

interface TVRemote
{
	public void powerButton();
	public void volumeButton();
	public void channelButton();

}

interface SmartTVRemote extends TVRemote
{
	void netflix();
	void youtube();
	
}

class TV implements SmartTVRemote
{

	@Override
	public void powerButton() {
		System.out.println("Power On and Power Off");
	}

	@Override
	public void volumeButton() {
		System.out.println("Volume On and Volume Off");
		
	}

	@Override
	public void channelButton() {
		System.out.println("Channel Change");
		
	}

	@Override
	public void netflix() {
		System.out.println("Netflix option");
		
	}

	@Override
	public void youtube() {
		System.out.println("Youtube option");	
	}
	
}

public class Interface {
	public static void main (String[] args) {
		TV ob=new TV();
		ob.powerButton();
		ob.volumeButton();
		ob.channelButton();
	}
}

	