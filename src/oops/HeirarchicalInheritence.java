package oops;

class Animall{
	
	public void animalMethod() {
		System.out.println("animal properties");
	}
}

class Lion extends Animall{
	
	public void lionMethod() {
		System.out.println("lion properties");
	}
}

class Tiger extends Animall{
	
	public void tigerMethod() {
		System.out.println("tiger properties");
	}
}


public class HeirarchicalInheritence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tiger obj1=new Tiger();
		obj1.tigerMethod();
		obj1.animalMethod();
		
		Lion obj2=new Lion();
		obj2.lionMethod();
		obj2.animalMethod();
		AccessModifier obj=new AccessModifier();
		obj.show();
	}

}
