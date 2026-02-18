package arraypkg;

import java.util.Scanner;

public class StringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String[] fruits= new String[5];
		fruits[0]="apple";
		fruits[1]="banana";
		fruits[2]="pineapple";
		fruits[3]="kiwi";
		fruits[4]="orange";
		for(int i=0;i<=4;i++)
		{
			System.out.println(fruits[i]);
		}
	}

}
