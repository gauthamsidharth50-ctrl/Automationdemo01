package stringpkg;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string: ");
		String s1=sc.nextLine();
		String rev="";
		for(int i=s1.length()-1;i>=0;i--) {
			rev= rev + s1.charAt(i);
		}
		System.out.println("after reversing: ");
		System.out.println(rev);
		
		if(s1.equals(rev)) {
			System.out.println("entered string is palindrome");
		}
		else {
			System.out.println("entered string is not a palindrome");
		}
	}

}
