package oops;

abstract class Monkey{
	abstract public void jump();
	abstract public void bite();
}

interface BasicAnimal{
	public void eat();
	public void sleep();
}
public class Human extends Monkey implements BasicAnimal {

	public static void main(String[] args) {
		
		Human obj1= new Human();
		obj1.jump();
		obj1.bite();
		obj1.eat();
		obj1.sleep();
	}

	@Override
	public void eat() {
		
		System.out.println("eat - basic animal");
	}

	@Override
	public void sleep() {
	
		System.out.println("sleep - basic animal");
	}

	@Override
	public void jump() {
		
		System.out.println("jump - monkey");
	}

	@Override
	public void bite() {
		
		System.out.println("bite - monkey");
	}

}
