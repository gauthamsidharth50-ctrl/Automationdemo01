package basicpkg;

public class Swapping {
	public static void main(String[] args) {
		int a1=10,b1=15,temp;
		System.out.println("before swapping, a1= "+a1);
		System.out.println("before swapping, b1= "+ b1);
		temp=a1;
		a1=b1;
		b1=temp;
		System.out.println("after swapping, a1= "+a1);
		System.out.println("after swapping, b1= "+ b1);
		
		//now a1=15,b1=10
		//without temp variable
		System.out.println("before swapping, a1="+a1);
		System.out.println("before swapping, b1=" +b1);
		
		a1=a1+b1;
		b1=a1-b1;
		a1=a1-b1;
		System.out.println("after swapping, a1= "+a1);
		System.out.println("after swapping, b1= " +b1);
		
	}
}
