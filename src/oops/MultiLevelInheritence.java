package oops;

class Animal{
	
	public void animalMethod() {
		System.out.println("animal properties");
	}
}

class Dog extends Animal{
	
	public void dogMethod() {
		System.out.println("dog properties");
	}
}

class Puppy extends Dog{
	
	public void puppyMethod(){
		System.out.println("puppy properties");
	}
}
public class MultiLevelInheritence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Puppy obj1=new Puppy();
		obj1.puppyMethod();
		obj1.dogMethod();
		obj1.animalMethod();
	}

}
