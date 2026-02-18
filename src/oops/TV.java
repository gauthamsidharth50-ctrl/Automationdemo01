package oops;

interface TVRemote{
	public void volUp();
	public void volDown();
}

interface SmartTVRemote extends TVRemote{
	public void iconButtons();
	public void sensor();
}
public class TV  implements SmartTVRemote{
	
	@Override
	public void volUp() {
		
		System.out.println("volume up - tv remote");
	}

	@Override
	public void volDown() {
		
		System.out.println("volume down - tv remote");
	}

	@Override
	public void iconButtons() {
		
		System.out.println("icon buttons - smart tv remote");
	}

	@Override
	public void sensor() {
		
		System.out.println("sensor - smart tv remote");
	}

	public static void main(String[] args) {
		
		TV obj1=new TV();
		obj1.volUp();
		obj1.volDown();
		obj1.iconButtons();
		obj1.sensor();
	}

	
}
