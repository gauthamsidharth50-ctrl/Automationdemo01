package oops;

class Parent1{
	public void job() {
		System.out.println("engineer");
	}
}

class Son extends Parent1{

	@Override
	public void job() {
		System.out.println("doctor");
		super.job();
	}
	
}

public class MethodOverriding {

	public static void main(String[] args) {
		Son obj1=new Son();
		obj1.job();
//		Parent1 obj2=new Parent1();
//		obj2.job();
	}

}
