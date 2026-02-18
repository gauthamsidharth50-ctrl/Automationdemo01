package stringpkg;

import java.util.Scanner;

public class StringReverse2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s1=sc.nextLine();
		String[] parts=s1.split(" ");
	
		 for (int i=parts.length-1;i>= 0;i--) {
	            System.out.print(parts[i] + " ");
	        }
//		String rev="" ;
//		for(int i =parts.length-1;i>=0;i--) {
//			rev+=parts[i];
//		}
//		
//		for(int i=0;i<rev.length();i++) {
//			System.out.print(rev.charAt(i));
//		}
//		String ar=sc.nextLine();
//		ar=ar.replace(" ", "");
//		for(int i=0;i<=ar.length()-1;i++) {
//			System.out.print(ar.charAt(i)+ " ");
//		}
	}

}
