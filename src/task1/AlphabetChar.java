package task1;

import java.util.Scanner;

public class AlphabetChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a character");
		char c = sc.next().charAt(0);
		if(c>='a' && c<='z' || c>='A' && c<='Z' ) {
			System.out.println("an alphabet");
		}
		else {
			System.out.println("not an alphabet");
		}
	}

}
