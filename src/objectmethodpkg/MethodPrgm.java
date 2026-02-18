package objectmethodpkg;

public class MethodPrgm {

	public static void main(String[] args) {
		MethodPrgm obj1=new MethodPrgm();
		obj1.add();
		obj1.sub(20, 10);
		System.out.println("multiplication: " + obj1.mul());
		System.out.println("division: " + obj1.div(20, 3));
		System.out.println(obj1.nameLength("sachin"));
	}
	
	//w/o return type and parameter
	public void add() {
		int a=10,b=20;
		int sum=a+b;
		System.out.println("addition: " + sum);
	}
	
	//w/o return type and w parameter
	public void sub(int a,int b) {
		int sub=a-b;
		System.out.println("subtraction: "+ sub);
	}
	
	//w return type and w/o parameters
	public int mul() {
		int a=5,b=4;
		int mul=a*b;
		return mul;
	}
	
	//w return type and w parameter
	public float div(int a,int b) {
		float div=a/b;
		return div;
	}
	
	public int nameLength(String name) {
		int length=name.length();
		return length;
	}
}
