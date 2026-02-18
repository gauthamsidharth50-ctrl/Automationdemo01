package oops;

class Parent{
	int age;
	public void parentMethod() {
		System.out.println("parent properties");
	}
}

class Child extends Parent{
	
	public void childMethod() {
		System.out.println("child properties");
	}
}

public class SingleLevelInheritence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child obj1=new Child();
		obj1.childMethod();
		obj1.parentMethod();
	}

}
