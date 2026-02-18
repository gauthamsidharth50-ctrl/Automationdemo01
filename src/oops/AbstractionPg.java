package oops;

abstract class Carr{
	public void acceleration() {
		System.out.println("car has acceleration");
	}
	
	abstract public void mileage();
}

class Kia extends Carr{
	
	@Override
	public void mileage() {
		System.out.println("mileage of kia is 10km/hr");
		
	}
	
}

class Bmw extends Carr{

	@Override
	public void mileage() {
		System.out.println("mileage of bmw is 12km/hr");
	}
	
}
public class AbstractionPg {

	public static void main(String[] args) {
		Kia obj1=new Kia();
		obj1.mileage();
		obj1.acceleration();
		
		Bmw obj2=new Bmw();
		obj2.mileage();
		obj2.acceleration();
	}

}
