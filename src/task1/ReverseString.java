package task1;

import java.util.Scanner;

public class ReverseString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string: ");
		String s1=sc.nextLine();
		String rev="";
		for(int i=s1.length()-1;i>=0;i--) {
			rev= rev + s1.charAt(i);
		}
		System.out.println("after reversing: ");
		System.out.println(rev);
	}
}
