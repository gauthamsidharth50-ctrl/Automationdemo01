package stringpkg;

import java.util.Scanner;

public class StringMethods {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter string 1: ");
	String s1=sc.nextLine();
	System.out.println("enter string 2: ");
	String s2=sc.nextLine();
	
				//concat()
//	System.out.println("before concatination: ");
//	System.out.println(s1);
//	System.out.println(s2);
//	System.out.println("after concatination: ");
//	System.out.println(s1.concat(s2));
//	
				//contains()
//	System.out.println(s1.contains(s2));
//	
				//equals() & equalignorecase()
//	System.out.println(s1.equals(s2));
//	System.out.println(s1.equalsIgnoreCase(s2));
	
				//startwith() & endswith()
//	System.out.println(s1.startsWith(s2));
//	System.out.println(s1.endsWith(s2));
//	
				//trim()
//	System.out.println(s1.trim());
//	System.out.println(s2.trim());
//	
				//length()
//	System.out.println(s1.length());
//	System.out.println(s2.length());
	
				//charAt()
//	System.out.println(s1.charAt(4));
//	System.out.println(s2.charAt(5));
	
				//substring
//	System.out.println(s1.substring(1, 4));
//	System.out.println(s2.substring(1, 4));
	
				//split()
	String s3="hello welcome to luminar";
	String[] ar=s3.trim().split(" ");
	for(String temp:ar) {
		System.out.println(temp);
	}
	
				//tochararray
//	char[] c=s1.toCharArray();
//	for(char temp:c) {
//		System.out.println(temp);
//	}
//	
//				//replace
//	System.out.println(s3.replace("hello", "hi"));
//	
//				//touppercase & to lowercase
//	System.out.println(s1.toUpperCase());
//	System.out.println(s2.toLowerCase());
}
}
