package oops;

public class MethodOverloading {
	
	public void add() {
		int a=10,b=20;
		int sum= a+b;
		System.out.println(sum);
	}
	
	public void add(int a,int b) {
		int sum=a+b;
		System.out.println(sum);
	}
	
	public void add(int a,double b) {
		double sum= a+b;
		System.out.println(sum);
	}
	
	public void add(double a,int b) {
		double sum=a+b;
		System.out.println(sum);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverloading obj1=new MethodOverloading();
		obj1.add();
		obj1.add(3, 5);
		obj1.add(4, 7.5);
		obj1.add(5.3, 7);
	}

}
