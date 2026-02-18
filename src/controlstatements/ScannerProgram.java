package controlstatements;

import java.util.Scanner;

public class ScannerProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter two number: ");
		Scanner sc=new Scanner(System.in);
		int a = sc.nextInt();
		int b=sc.nextInt();
		System.out.println("enter your name: ");
		String name=sc.next();
		System.out.println(name);
		System.out.println(a+b);
		
	}

}
