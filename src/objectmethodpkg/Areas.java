package objectmethodpkg;

import java.util.Scanner;

public class Areas {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Areas obj1=new Areas();
		System.out.println("enter the radius of circle: ");
		int r=sc.nextInt();
		System.out.println("enter the length of rectangle: ");
		int l=sc.nextInt();
		System.out.println("enter the breadth of rectangle: ");
		int b=sc.nextInt();
		obj1.triangle();
		obj1.circle(r);
		System.out.println("area of square: "+obj1.square());
		System.out.println("area of rectangle: "+obj1.rectangle(l, b));
	}
	
	public void triangle() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter base b of triangle: ");
		int b=sc.nextInt();
		System.out.println("enter height h of traingle: ");
		int h=sc.nextInt();
		double area=0.5*b*h;
		System.out.println("area of triangle: "+area);
	}
	
	public void circle(int r) {
		double area=3.14*r*r;
		System.out.println("area of circle: "+area);
	}
	
	public int square() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter sides of square a: ");
		int a=sc.nextInt();
		int area=a*a;
		return area;
	}
	
	public int rectangle(int l,int b) {
		int area=l*b;
		return area;
	}
}
