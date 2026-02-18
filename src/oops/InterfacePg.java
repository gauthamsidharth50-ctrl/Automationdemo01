package oops;

interface Bike{
	public void acceleration();
	public void speed();
}

interface Models{
	public void designs();
}

class Pulsar implements Bike,Models{

	@Override
	public void designs() {
		System.out.println("desgin-pulsar");
	}

	@Override
	public void acceleration() {
		System.out.println("acceleration-pulsar");
	}

	@Override
	public void speed() {
		System.out.println("speed-pulsar");
	}
	
}

class Xpulse implements Bike,Models{

	@Override
	public void designs() {
		System.out.println("design-xpulse");
	}

	@Override
	public void acceleration() {
		System.out.println("acceleration-xpulse");
	}

	@Override
	public void speed() {
		System.out.println("speed-xpulse");
	}
	
}
public class InterfacePg {

	public static void main(String[] args) {
		Pulsar obj1=new Pulsar();
		Xpulse obj2=new Xpulse();
		
		obj1.acceleration();
		obj1.speed();
		obj1.designs();
		
		
		obj2.acceleration();
		obj2.speed();
		obj2.designs();
	}

}
