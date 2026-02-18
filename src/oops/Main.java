package oops;

class Vehicle {

	public void drive() {
		System.out.println("driving a car");
	}	
	
}

class Car extends Vehicle{

	@Override
	public void drive() {
		System.out.println("repairing a car");
		super.drive();
	}
	
}

public class Main{
	public static void main(String[] args) {
		Car obj1=new Car();
		obj1.drive();
	
	}
}